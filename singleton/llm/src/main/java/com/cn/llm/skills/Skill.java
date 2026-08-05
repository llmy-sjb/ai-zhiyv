package com.cn.llm.skills;

import java.util.Map;

/**
 * Skill 接口 - 定义可被 LLM 调用的工具
 * 每个 Skill 提供 JSON Schema 格式的参数定义和实际执行逻辑
 */
public interface Skill {

    /** 工具名称（用于 function_call 的 name 字段） */
    String getName();

    /** 工具描述（LLM 据此判断何时调用） */
    String getDescription();

    /** 参数定义（JSON Schema 格式，OpenAI 兼容） */
    Map<String, Object> getParameters();

    /** 执行工具，返回结果文本 */
    String execute(Map<String, Object> args);
}
