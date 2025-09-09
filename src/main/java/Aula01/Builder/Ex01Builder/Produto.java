package Aula01.Builder.Ex01Builder;

public class Produto {

    private String cpu;
    private String gpu;
    private String ram;
    private String ssd;
    private String placaMae;
    private String cooler;

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public void setSsd(String ssd) {
        this.ssd = ssd;
    }

    public void setPlacaMae(String placaMae) {
        this.placaMae = placaMae;
    }

    public void setCooler(String cooler) {
        this.cooler = cooler;
    }


    @Override
    public String toString() {
        return "Produto{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", ram='" + ram + '\'' +
                ", ssd='" + ssd + '\'' +
                ", placaMae='" + placaMae + '\'' +
                ", cooler='" + cooler + '\'' +
                '}';
    }
}
