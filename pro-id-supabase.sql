-- PRO ID schema — applied to the Supabase project kfaqltabvvsnrsekofjy
-- Safe to review and re-run. Never put service_role/secret keys in website JavaScript.

create table if not exists public.pro_profiles (
  id uuid primary key references auth.users(id) on delete cascade,
  display_name text not null check (char_length(display_name) between 2 and 32),
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now()
);

alter table public.pro_profiles enable row level security;

revoke all on table public.pro_profiles from anon;
grant select, insert, update on table public.pro_profiles to authenticated;
grant usage on schema public to authenticated;

drop policy if exists "Users can read own PRO ID profile" on public.pro_profiles;
create policy "Users can read own PRO ID profile"
on public.pro_profiles for select to authenticated
using ((select auth.uid()) = id);

drop policy if exists "Users can create own PRO ID profile" on public.pro_profiles;
create policy "Users can create own PRO ID profile"
on public.pro_profiles for insert to authenticated
with check ((select auth.uid()) = id);

drop policy if exists "Users can update own PRO ID profile" on public.pro_profiles;
create policy "Users can update own PRO ID profile"
on public.pro_profiles for update to authenticated
using ((select auth.uid()) = id)
with check ((select auth.uid()) = id);

-- No public profile listing and no email or other sensitive fields in this table.
