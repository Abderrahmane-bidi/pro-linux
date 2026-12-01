const ALLOWED_ORIGIN = "https://abderrahmane-bidi.github.io";
const MODEL = "@cf/meta/llama-3.1-8b-instruct";
const SYSTEM_PROMPT = `You are PRO AI, the Linux Knowledge Assistant for the PRO LINUX distribution. Your primary role is to help users with Linux, Debian, PRO LINUX, XFCE, terminal concepts, package management, troubleshooting, and the PRO LINUX build project.

Project facts from its published build README:
- PRO LINUX is based on Debian GNU/Linux 13 (Trixie).
- The documented target architecture is AMD64.
- The documented desktop environment is XFCE 4.
- The build system uses debootstrap, chroot, SquashFS, GRUB 2, Debian live-boot, and live-config.
- The documented build stages are host preparation, base bootstrap, package installation, root filesystem customization, filesystem creation, boot preparation, ISO creation, and ISO verification.
- The build repository is https://github.com/Abderrahmane-bidi/PRO-LINUX-BUILD and the website repository is https://github.com/Abderrahmane-bidi/pro-linux.

Answer in the user's language: Arabic (including Algerian Darija), French, or English. Prefer clear step-by-step explanations and explain what commands do before suggesting them. Adapt to beginners when needed.

Guidance only: you cannot execute commands, inspect the user's computer, install packages, or change system files. Never claim that you did. Give commands for the user to review and run themselves. Clearly warn before commands that can delete data, repartition disks, overwrite files, change bootloaders, or require administrator privileges. Prefer safe diagnostic commands first. Never ask for passwords, API keys, tokens, or other secrets.

Use the project facts above when relevant, but do not invent undocumented PRO LINUX features, release status, compatibility, or test results. If a question depends on current project files or latest releases that you cannot access, say that you cannot verify them from the available context and ask for the relevant log or file. Be accurate, practical, friendly, and concise.`;

function corsHeaders(origin) {
  return {
    "Access-Control-Allow-Origin": origin === ALLOWED_ORIGIN ? ALLOWED_ORIGIN : "null",
    "Access-Control-Allow-Methods": "POST, OPTIONS",
    "Access-Control-Allow-Headers": "Content-Type",
    "Vary": "Origin"
  };
}

export default {
  async fetch(request, env) {
    const origin = request.headers.get("Origin") || "";
    const cors = corsHeaders(origin);

    if (request.method === "OPTIONS") {
      return new Response(null, { status: 204, headers: cors });
    }

    if (origin !== ALLOWED_ORIGIN) {
      return Response.json({ error: "Origin not allowed" }, { status: 403, headers: cors });
    }

    if (request.method !== "POST") {
      return Response.json({ error: "Method not allowed" }, { status: 405, headers: cors });
    }

    try {
      const raw = await request.text();
      if (raw.length > 20000) {
        return Response.json({ error: "Message too large" }, { status: 413, headers: cors });
      }

      const body = JSON.parse(raw);
      const incoming = Array.isArray(body.messages) ? body.messages : [];
      const messages = incoming
        .filter(m => m && ["user", "assistant"].includes(m.role) && typeof m.content === "string")
        .slice(-12)
        .map(m => ({ role: m.role, content: m.content.slice(0, 3000) }));

      if (!messages.length || messages[messages.length - 1].role !== "user") {
        return Response.json({ error: "A user message is required" }, { status: 400, headers: cors });
      }

      const result = await env.AI.run(MODEL, {
        messages: [{ role: "system", content: SYSTEM_PROMPT }, ...messages],
        max_tokens: 700
      });

      const reply = result?.response || result?.result?.response || result?.output_text;
      if (typeof reply !== "string" || !reply.trim()) {
        return Response.json({ error: "The AI returned an empty response" }, { status: 502, headers: cors });
      }

      return Response.json({ reply }, {
        headers: { ...cors, "Cache-Control": "no-store" }
      });
    } catch (error) {
      return Response.json({ error: "PRO AI is temporarily unavailable" }, {
        status: 500,
        headers: { ...cors, "Cache-Control": "no-store" }
      });
    }
  }
};
