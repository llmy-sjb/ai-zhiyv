package com.cn.llm.skills;

import com.cn.llm.skills.dto.ToolCallResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Skill 注册中心
 * 管理所有可用的 Skill，提供注册、查询、执行功能
 */
@Slf4j
@Component
public class SkillRegistry {

    private final Map<String, Skill> skills = new ConcurrentHashMap<>();

    /** 注册一个 Skill */
    public void register(Skill skill) {
        skills.put(skill.getName(), skill);
        log.info("注册 Skill: {}", skill.getName());
    }

    /** 批量注册 */
    public void registerAll(Collection<Skill> skillList) {
        for (Skill skill : skillList) {
            register(skill);
        }
    }

    /** 注销一个 Skill */
    public void unregister(String name) {
        skills.remove(name);
    }

    /** 获取所有已注册的 Skill */
    public Collection<Skill> getAllSkills() {
        return Collections.unmodifiableCollection(skills.values());
    }

    /** 根据名称获取 Skill */
    public Skill getSkill(String name) {
        return skills.get(name);
    }

    /** 执行指定工具 */
    public ToolCallResult execute(String toolName, String toolCallId, Map<String, Object> args) {
        Skill skill = skills.get(toolName);
        if (skill == null) {
            log.warn("Skill 不存在: {}", toolName);
            return ToolCallResult.failure(toolCallId, toolName, "工具 " + toolName + " 未注册");
        }
        try {
            String result = skill.execute(args);
            log.info("Skill {} 执行成功: {}", toolName, result);
            return ToolCallResult.success(toolCallId, toolName, result);
        } catch (Exception e) {
            log.error("Skill {} 执行失败: {}", toolName, e.getMessage());
            return ToolCallResult.failure(toolCallId, toolName, e.getMessage());
        }
    }

    /** 获取 Skill 数量 */
    public int count() {
        return skills.size();
    }
}
