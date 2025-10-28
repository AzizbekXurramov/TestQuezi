public class SavollarData {
    private String savol;
    private String javobA;
    private String javobB;
    private String javobC;
    private String tugriJavob;

    public SavollarData(String savol, String javobA, String javobB, String javobC, String tugriJavob) {
        this.savol = savol;
        this.javobA = javobA;
        this.javobB = javobB;
        this.javobC = javobC;
        this.tugriJavob = tugriJavob;
    }

    public String getSavol() {
        return savol;
    }

    public String getJavobA() {
        return javobA;
    }

    public String getJavobB() {
        return javobB;
    }

    public String getJavobC() {
        return javobC;
    }
    public String getTugriJavob() {
        return tugriJavob;
    }
    public boolean tekshirish(String foydalanuvchiJavobi){
        return foydalanuvchiJavobi.equalsIgnoreCase(tugriJavob);
    }

}
