# PRO ID — Authentication setup

PRO ID is connected to the Supabase project created for the PRO LINUX website.

## Current project

- Project name: `PRO-ID`
- Project reference: `kfaqltabvvsnrsekofjy`
- Region: `eu-west-3` (Paris)
- Project URL: `https://kfaqltabvvsnrsekofjy.supabase.co`
- The browser page uses the Supabase publishable key. This key is designed for public client use; never put a secret or service-role key in website JavaScript.

## Already completed

- Created the Supabase project.
- Created `public.pro_profiles` with a user ID, display name and timestamps.
- Enabled Row Level Security (RLS).
- Added SELECT, INSERT and UPDATE policies that restrict each signed-in user to their own profile.
- Revoked profile-table access from the unauthenticated `anon` role.
- Connected the PRO ID page to Supabase Auth for email/password sign-up, sign-in and sign-out.

## Dashboard settings still required

1. Open the project's **Authentication → URL Configuration**.
2. Set the Site URL to `https://abderrahmane-bidi.github.io/pro-linux/`.
3. Add this exact Redirect URL: `https://abderrahmane-bidi.github.io/pro-linux/pro-id.html`.
4. Open **API Settings** and ensure the `public` schema is exposed to the Data API. The profile table has explicit grants and RLS; schema exposure is a separate setting.
5. In **Authentication → Sign In / Providers**, keep Email enabled and enable email confirmation before public launch.
6. Configure reliable email delivery and review rate limits before inviting users.

## Age, privacy and launch safeguards

- The page asks users to self-confirm they are at least 16. This is a self-declaration, not verified age assurance.
- Before public launch, review the age rule against applicable law and the provider's terms, and publish Terms of Service and a Privacy Policy.
- Do not collect full birth dates or identity documents unless genuinely required.
- Public browsing and ISO downloads remain available without an account. Accounts should be required only for optional community features.
- Do not add email addresses or private profile fields to public profile queries.

## Testing checklist

After the Dashboard settings above are saved, test with a dedicated test account:
- Sign up and receive the confirmation email.
- Open the confirmation link and return to the PRO ID page.
- Sign in and sign out.
- Verify the profile table only returns the signed-in user's own row.
- Test a second test account to confirm that profiles cannot be read or modified across accounts.
- Configure and test password recovery and account deletion before public launch.

Never commit passwords, database passwords, Supabase secret keys or the service-role key. The publishable key in `pro-id.html` is intended for browser use; RLS remains mandatory.
