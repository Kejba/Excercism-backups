public class LogLine {
    private String logLine;

    public LogLine(String logLine) {
        this.logLine = logLine;
    }

    public LogLevel getLogLevel() {
        int startIndex = logLine.indexOf("[") + 1;
        int endIndex = logLine.indexOf("]");
        String level = logLine.substring(startIndex, endIndex);

        switch(level) {
            case "TRC":
                return LogLevel.TRACE;
            case "DBG":
                return LogLevel.DEBUG;
            case "INF":
                return LogLevel.INFO;
            case "WRN":
                return LogLevel.WARNING;
            case "ERR":
                return LogLevel.ERROR;
            case "FTL":
                return LogLevel.FATAL;
            default:
                return LogLevel.UNKNOWN;
        }
      
    }

    public String getOutputForShortLog() {
        int code = getLogLevel().getLogCode();
        int startIndex = logLine.indexOf(":") + 1;
        String message = logLine.substring(startIndex).strip();

        return String.format("%s:%s", code, message);
    }
}
