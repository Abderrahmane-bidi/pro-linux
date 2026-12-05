# PRO ID — Authentication setup

PRO ID is currently a static preview. No credentials are collected and registration is not active.

## Recommended launch architecture

- Supabase Auth for email/password registration, email confirmation, password reset and sessions.
- Supabase Postgres for the minimal profile table in `pro-id-supabase.sql`.
- Row Level Security (RLS) enabled before any user data is stored.
- Keep the Supabase publishable/anon key in the client only; **never** expose the `service_role` key in GitHub Pages or browser JavaScript.

## Setup checklist

1. Create a Supabase project under an account controlled by the project owner.
2. In Supabase SQL Editor, review and run `pro-id-supabase.sql`.
3. In Authentication settings, enable email confirmation and configure password reset.
4. Add the exact GitHub Pages site URL and its PRO ID page URL to the allowed redirect URLs.
5. Configure email delivery and review the provider's rate limits and anti-abuse settings.
6. Decide and publish Terms of Service and Privacy Policy before collecting personal data.
7. Confirm the minimum-age rule with applicable law and the authentication provider's terms. Do not collect full birth dates or identity documents unless genuinely required.
8. Only after the owner supplies the project URL and publishable key should the frontend be connected and tested.

## Important

- Public website browsing and ISO downloads remain available without an account.
- Require an account only for optional community actions such as comments or voting.
- Never commit passwords, private API keys, database passwords, or the Supabase service-role key.
- Test sign-up, email confirmation, sign-in, sign-out, password reset, account deletion and RLS with separate test users before launch.
