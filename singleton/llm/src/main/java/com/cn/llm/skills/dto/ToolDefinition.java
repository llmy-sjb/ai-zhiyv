package com.cn.llm.skills.dto;

import com.cn.llm.skills.Skill;
import lombok.Data;

import java.util.*;

/**
 * 工具定义 DTO - 将 Skill 转为 OpenAI 兼容的 tools 参数格式
 */
@Data
public class ToolDefinition {

    private String type = "function";
    private Map<String, Object> function;

    private ToolDefinition() {}

    /** 从 Skill 构建 OpenAI 兼容的 tool 定义 */
    public static ToolDefinition fromSkill(Skill skill) {
        ToolDefinition def = new ToolDefinition();
        Map<String, Object> func = new LinkedHashMap<>();
        func.put("name", skill.getName());
        func.put("description", skill.getDescription());
        func.put("parameters", skill.getParameters());
        def.setFunction(func);
        return def;
    }

    /** 批量转换 */
    public static List<Map<String, Object>> toToolsList(Collection<Skill> skills) {
        List<Map<String, Object>> tools = new ArrayList<>();
        for (Skill skill : skills) {
            Map<String, Object> tool = new LinkedHashMap<>();
            tool.put("type", "function");
            Map<String, Object> func = new LinkedHashMap<>();
            func.put("name", skill.getName());
            func.put("description", skill.getDescription());
            func.put("parameters", skill.getParameters());
            tool.put("function", func);
            tools.add(tool);
        }
        return tools;
    }
}
