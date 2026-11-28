-- Goal Thread moved from www.goalthread.co.in to www.goalthread.in.
UPDATE store
SET base_url = 'https://www.goalthread.in'
WHERE slug = 'goal-thread';

UPDATE product
SET product_url = REPLACE(product_url, 'https://www.goalthread.co.in', 'https://www.goalthread.in')
WHERE product_url LIKE 'https://www.goalthread.co.in%';
