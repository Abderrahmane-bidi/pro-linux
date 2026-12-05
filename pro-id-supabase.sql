-- PRO ID starter schema for Supabase
-- Run only after creating a Supabase project and reviewing the policies.
-- Never put the service_role key in website JavaScript.

create table if not exists public.pro_profiles (
  id uuid primary key references auth.users(id) on delete cascade,
  display_name text not null check (char_length(display_name) between 2 and 40),
  created_at timestamptz not null default now(),
  updated_at timestamptz not null default now()
);

alter table public.pro_profiles enable row level security;

-- A signed-in user may read only their own profile.
create policy "Users read own PRO ID profile"
on public.pro_profiles for select
to authenticated
using (auth.uid() = id);

-- A signed-in user may create only their own profile.
create policy "Users create own PRO ID profile"
on public.pro_profiles for insert
to authenticated
with check (auth.uid() = id);

-- A signed-in user may update only their own profile.
create policy "Users update own PRO ID profile"
on public.pro_profiles for update
to authenticated
using (auth.uid() = id)
with check (auth.uid() = id);

-- Do not add public profile listing, public email fields, or admin secrets here.
