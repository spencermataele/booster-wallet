create table supporter(
                          id uuid primary key,
                          email text not null,
                          name text,
                          purchase_ts timestamptz not null default now(),
                          status text not null,
                          serial text not null unique,
                          apple_device_tokens jsonb not null default '[]',
                          google_object_ids jsonb not null default '[]',
                          samsung_card_ids jsonb not null default '[]',
                          expires_on date not null
);
-- merchant, offer, redemption, admin_user … (similar)
