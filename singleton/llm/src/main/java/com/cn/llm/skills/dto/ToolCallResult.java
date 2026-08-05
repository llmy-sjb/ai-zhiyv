package com.cn.llm.skills.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 工具调用结果 DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ToolCallResult {

    /** tool_call 的 id */
    private String toolCallId;

    /** 工具名称 */
    private String toolName;

    /** 执行结果文本 */
    private String content;

    /** 是否执行成功 */
    private boolean success = true;

    /** 错误信息 */
    private String error;

    public static ToolCallResult success(String toolCallId, String toolName, String content) {
        return new ToolCallResult(toolCallId, toolName, content, true, null);
    }

    public static ToolCallResult failure(String toolCallId, String toolName, String error) {
        return new ToolCallResult(toolCallId, toolName, null, false, error);
    }
}
