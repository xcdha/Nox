-- 首 token 延迟（毫秒）：请求发出到首个可见内容到达。
-- 0 表示未知（旧消息、非流式调用，或该次请求没记录到）。
ALTER TABLE agent_messages ADD COLUMN firstTokenLatencyMs INTEGER NOT NULL DEFAULT 0;

-- 生成速度（tok/s × 1000，整数存）：避免浮点列跨版本精度差异。
-- 用 102 tok/s 举例存 102000；0 表示未知。
ALTER TABLE agent_messages ADD COLUMN generationSpeedMilli INTEGER NOT NULL DEFAULT 0;
