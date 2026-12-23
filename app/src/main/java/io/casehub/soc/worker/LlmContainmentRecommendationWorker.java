package io.casehub.soc.worker;

import io.casehub.api.model.AgentWorkerFunction;
import io.casehub.api.model.ai.WorkerAgentInvoker;
import dev.langchain4j.model.chat.ChatModel;
import io.casehub.worker.api.Worker;

public final class LlmContainmentRecommendationWorker {

    private LlmContainmentRecommendationWorker() {}

    public static Worker create(ChatModel chatModel) {
        if (chatModel == null) {
            return Worker.builder()
                         .name("llm-containment-rec")
                         .capabilityName("containment-recommendation")
                         .noFunction()
                         .build();
        }
        var invoker = new WorkerAgentInvoker(chatModel,
                SocAgentPrompts.CONTAINMENT_RECOMMENDATION, null, null, null, null, null, null);
        return Worker.builder()
                     .name("llm-containment-rec")
                     .capabilityName("containment-recommendation")
                     .function(new AgentWorkerFunction(invoker))
                     .build();
    }
}
