package com.example.Loan.kafka.config;

import com.example.Loan.kafka.topics.LoanTopics;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    private static final int PARTITIONS = 3;
    private static final int REPLICAS   = 1;

    // ── Application ──────────────────────────────────────────────────────────

    @Bean public NewTopic topicApplicationSubmitted() {
        return build(LoanTopics.APPLICATION_SUBMITTED);
    }

    @Bean public NewTopic topicApplicationRequireDoc() {
        return build(LoanTopics.APPLICATION_REQUIRE_DOC);
    }

    @Bean public NewTopic topicApplicationUploadedDoc() {
        return build(LoanTopics.APPLICATION_UPLOADED_DOC);
    }

    @Bean public NewTopic topicApplicationDocReceived() {
        return build(LoanTopics.APPLICATION_DOC_RECEIVED);
    }

    @Bean public NewTopic topicApplicationToUnderwriting() {
        return build(LoanTopics.APPLICATION_TO_UNDERWRITING);
    }

    // ── Underwriting ─────────────────────────────────────────────────────────

    @Bean public NewTopic topicUndCreditCheck() {
        return build(LoanTopics.UND_CREDIT_CHECK);
    }

    @Bean public NewTopic topicUndCreditChecked() {
        return build(LoanTopics.UND_CREDIT_CHECKED);
    }

    @Bean public NewTopic topicUndRisk() {
        return build(LoanTopics.UND_RISK);
    }

    @Bean public NewTopic topicUndRecommend() {
        return build(LoanTopics.UND_RECOMMEND);
    }

    // ── Decision ─────────────────────────────────────────────────────────────

    @Bean public NewTopic topicDecision() {
        return build(LoanTopics.DECISION);
    }

    @Bean public NewTopic topicDecisionApproved() {
        return build(LoanTopics.DECISION_APPROVED);
    }

    @Bean public NewTopic topicDecisionRejected() {
        return build(LoanTopics.DECISION_REJECTED);
    }

    // ── Disbursement ─────────────────────────────────────────────────────────

    @Bean public NewTopic topicDisburse() {
        return build(LoanTopics.DISBURSE);
    }

    // ─────────────────────────────────────────────────────────────────────────

    private NewTopic build(String name) {
        return TopicBuilder.name(name)
                .partitions(PARTITIONS)
                .replicas(REPLICAS)
                .build();
    }
}
