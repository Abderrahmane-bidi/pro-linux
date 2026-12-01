# PRO AI backend

This folder contains the secure Cloudflare Worker backend for the PRO LINUX website chat.

## Deploy

1. Create/sign in to a Cloudflare account and enable Workers AI.
2. In the GitHub repository settings, add Actions secrets named:
   - `CLOUDFLARE_API_TOKEN` (a Cloudflare API token with permission to deploy Workers and use Workers AI)
   - `CLOUDFLARE_ACCOUNT_ID`
3. Run the **Deploy PRO AI Worker** workflow from the Actions tab.
4. Copy the deployed `pro-ai-api.<account-subdomain>.workers.dev` URL and set it as `proAIEndpoint` in the website's `index.html`.

Workers AI usage may incur charges depending on account plan and usage. Never put Cloudflare tokens or other secrets in website JavaScript.

The Worker only accepts browser requests from `https://abderrahmane-bidi.github.io`, validates message size, and limits conversation history.
