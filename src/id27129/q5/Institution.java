package id27129.q5;

public class Institution extends Entity {
    private String name; private String code;
    public Institution(int id, String name, String code){ super(id); if (code==null||code.length()<3) throw new IllegalArgumentException("code>=3"); this.name=name; this.code=code; }
}

