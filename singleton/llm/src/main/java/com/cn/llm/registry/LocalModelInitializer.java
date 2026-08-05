package com.cn.llm.registry;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * 本地模型注册初始化器
 * 当 open-router.remote-registry.enabled=false 时生效，直接写入 DeepSeek 模型列表
 */
@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "open-router.remote-registry", name = "enabled", havingValue = "false", matchIfMissing = false)
public class LocalModelInitializer {

    private final RemoteRegistryStore store;

    @PostConstruct
    public void init() {
        log.info("开始初始化本地模型注册表（DeepSeek 模型）");

        JSONArray models = new JSONArray();

        // DeepSeek-V3 对话模型
        models.add(createModel(
                "deepseek-chat",
                "DeepSeek-V3",
                "deepseek-chat",
                65536,
                new String[]{"text"},
                new String[]{"text"},
                false,
                "PAID"
        ));

        // DeepSeek-R1 推理模型
        models.add(createModel(
                "deepseek-reasoner",
                "DeepSeek-R1",
                "deepseek-reasoner",
                65536,
                new String[]{"text"},
                new String[]{"text"},
                true,
                "PAID"
        ));

        String json = JSON.toJSONString(models);
        store.update(json);
        log.info("本地模型注册表初始化完成，共 {} 个模型", models.size());
    }

    private JSONObject createModel(String id, String name, String slug, int maxTokens,
                                    String[] inputTypes, String[] outputTypes,
                                    boolean supportReasoning, String paymentMode) {
        JSONObject model = new JSONObject();
        model.put("id", id);
        model.put("name", name);
        model.put("model", slug);
        model.put("maxTokens", maxTokens);

        JSONArray inputArr = new JSONArray();
        for (String t : inputTypes) inputArr.add(t);
        model.put("inputType", inputArr);

        JSONArray outputArr = new JSONArray();
        for (String t : outputTypes) outputArr.add(t);
        model.put("outputType", outputArr);

        model.put("supportReasoning", supportReasoning);
        model.put("paymentMode", paymentMode);

        return model;
    }
}
