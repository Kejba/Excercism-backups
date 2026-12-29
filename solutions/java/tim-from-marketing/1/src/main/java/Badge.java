class Badge {
    private int id;
    private String name;
    private String department;
    
    public String print(Integer id, String name, String department) {
        String dept = (department != null) ? department.toUpperCase() : "OWNER";
        String prefix = (id != null) ? "[" + id + "] - " : "";
        return String.format("%s%s - %s", prefix, name, dept);
    }


    
}
