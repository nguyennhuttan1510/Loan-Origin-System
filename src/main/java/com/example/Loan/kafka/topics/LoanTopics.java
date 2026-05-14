package com.example.Loan.kafka.topics;

public final class LoanTopics {

    private LoanTopics() {}

    // ── Application ──────────────────────────────────────────────────────────
    public static final String APPLICATION_SUBMITTED      = "loan.application.submitted.event";
    public static final String APPLICATION_REQUIRE_DOC    = "loan.application.require.command";
    public static final String APPLICATION_UPLOADED_DOC   = "loan.application.uploaded.event";
    public static final String APPLICATION_DOC_RECEIVED   = "loan.document.received.event";
    public static final String APPLICATION_TO_UNDERWRITING = "loan.application.to-und.command";

    // ── Underwriting ─────────────────────────────────────────────────────────
    public static final String UND_CREDIT_CHECK   = "loan.und.credit.command";
    public static final String UND_CREDIT_CHECKED = "loan.und.credit-checked.event";
    public static final String UND_RISK           = "loan.und.risk.command";
    public static final String UND_RECOMMEND      = "loan.und.recommend.command";

    // ── Decision ─────────────────────────────────────────────────────────────
    public static final String DECISION          = "loan.decision.command";
    public static final String DECISION_APPROVED = "loan.decision.approved.event";
    public static final String DECISION_REJECTED = "loan.decision.rejected.event";

    // ── Disbursement ─────────────────────────────────────────────────────────
    public static final String DISBURSE = "loan.disburser.command";
}
