package io.casehub.soc.engine;

import dev.langchain4j.model.chat.ChatModel;
import io.casehub.soc.engine.spi.ContainmentExecutor;
import io.casehub.soc.engine.spi.ContainmentResult;
import io.casehub.soc.worker.LlmAttckMappingWorker;
import io.casehub.soc.worker.LlmContainmentRecommendationWorker;
import io.casehub.soc.worker.LlmIocEnrichmentWorker;
import io.casehub.soc.worker.RuleAttckMappingWorker;
import io.casehub.soc.worker.RuleContainmentExecutionWorker;
import io.casehub.soc.worker.RuleRagRetrievalWorker;
import io.casehub.soc.worker.RuleContainmentRecommendationWorker;
import io.casehub.soc.worker.RuleRecoveryVerificationWorker;
import io.casehub.soc.worker.SocRecoveryVerificationResultWorker;
import io.casehub.soc.worker.RuleCbrRetrievalWorker;
import io.casehub.soc.worker.RuleIocEnrichmentWorker;
import io.casehub.soc.engine.rag.SocRagRetrieveService;
import io.casehub.soc.threatintel.attck.AttckEnrichmentService;
import io.casehub.worker.api.Worker;

import java.time.Instant;
import java.util.List;

public final class SocInvestigationCaseDescriptor {

    private final ChatModel chatModel;
    private final io.casehub.soc.engine.cbr.SocCbrRetrieveService cbrRetrieveService;
    private final ContainmentExecutor containmentExecutor;
    private final AttckEnrichmentService attckEnrichmentService;
    private final SocRagRetrieveService ragRetrieveService;

    SocInvestigationCaseDescriptor() {
        this(null, null, null, null, null);
    }

    SocInvestigationCaseDescriptor(ChatModel chatModel,
                                   io.casehub.soc.engine.cbr.SocCbrRetrieveService cbrRetrieveService,
                                   ContainmentExecutor containmentExecutor,
                                   AttckEnrichmentService attckEnrichmentService,
                                   SocRagRetrieveService ragRetrieveService) {
        this.chatModel = chatModel;
        this.cbrRetrieveService = cbrRetrieveService;
        this.containmentExecutor = containmentExecutor;
        this.attckEnrichmentService = attckEnrichmentService;
        this.ragRetrieveService = ragRetrieveService;
    }

    List<Worker> workers() {
        ContainmentExecutor executor = containmentExecutor != null
                ? containmentExecutor
                : (a, p, c) -> ContainmentResult.success("default-no-op", Instant.now());
        return List.of(
                RuleCbrRetrievalWorker.create(cbrRetrieveService),
                RuleIocEnrichmentWorker.create(),
                LlmIocEnrichmentWorker.create(chatModel),
                RuleAttckMappingWorker.create(attckEnrichmentService),
                LlmAttckMappingWorker.create(chatModel),
                RuleRagRetrievalWorker.create(ragRetrieveService),
                RuleContainmentRecommendationWorker.create(),
                LlmContainmentRecommendationWorker.create(chatModel),
                RuleContainmentExecutionWorker.create(executor),
                RuleRecoveryVerificationWorker.create(),
                SocRecoveryVerificationResultWorker.create());
    }
}
