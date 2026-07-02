package project.GUSmodel;

public class Units {

    private int unitId;
    private String unitName;
    private double conversionFactor;

    public Units() {
    }

    public Units(int unitId, String unitName, double conversionFactor) {
        this.unitId = unitId;
        this.unitName = unitName;
        this.conversionFactor = conversionFactor;
    }

    public int getUnitId() {
        return unitId;
    }

    public String getUnitName() {
        return unitName;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }

    @Override
    public String toString() {
        return unitName;
    }
    /*
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Units{");
        sb.append("unitId=").append(unitId);
        sb.append(", unitName=").append(unitName);
        sb.append(", conversionFactor=").append(conversionFactor);
        sb.append('}');
        return sb.toString();
    }*/

}
