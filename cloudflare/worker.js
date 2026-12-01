const ALLOWED_ORIGIN = "https://abderrahmane-bidi.github.io";
const MODEL = "@cf/meta/llama-3.1-8b-instruct";
const SYSTEM_PROMPT = "You are PRO AI, the official helpful assistant for the PRO LINUX project. Be accurate, friendly, concise, and answer in the user's language (Arabic, Algerian Arabic, French, or English). Help with Linux, programming, computers, and general learning. Do not claim to have performed actions you have not performed. If unsure, say so.";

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
