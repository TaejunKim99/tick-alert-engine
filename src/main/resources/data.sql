insert into users (id, email, created_at)
values (1, 'test@tickalert.dev', now())
    on conflict (email) do nothing;