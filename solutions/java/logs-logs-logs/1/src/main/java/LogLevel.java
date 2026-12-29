public enum LogLevel {
    TRACE("TRC", 1),
    DEBUG("DBG", 2),
    INFO("INF", 4),
    WARNING("WRN", 5),
    ERROR("ERR", 6),
    FATAL("FTL", 42),
    UNKNOWN("UNKNOWN", 0);

    private final String logLevel;
    private final int code;

    LogLevel(String logLevel, int code) {
        this.logLevel = logLevel;
        this.code = code;
    }

    public String getLogLevel() {
        return this.logLevel;
    }

    public int getLogCode() {
        return this.code;
    }
}
