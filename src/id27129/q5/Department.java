package id27129.q5;

public class Department extends Institution {
    private String deptName; private String deptHead;
    public Department(int id, String name, String code, String deptName, String deptHead){ super(id,name,code); if (deptHead==null||deptHead.isEmpty()) throw new IllegalArgumentException("head required"); this.deptName=deptName; this.deptHead=deptHead; }
}

