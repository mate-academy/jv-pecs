package core.mate.academy.model;

/**
 * Add some custom fields that could be only in Truck
 * Do not remove no-field constructor
 */
public class Truck extends Machine {
    private int maxPayload;
    private int axleCount;
    private boolean isTipperBodyRaised;

    public Truck() {
    }

    public int getMaxPayload() {
        return maxPayload;
    }

    public void setMaxPayload(int maxPayload) {
        this.maxPayload = maxPayload;
    }

    public int getAxleCount() {
        return axleCount;
    }

    public void setAxleCount(int axleCount) {
        this.axleCount = axleCount;
    }

    public boolean isTipperBodyRaised() {
        return isTipperBodyRaised;
    }

    public void setTipperBodyRaised(boolean tipperBodyRaised) {
        isTipperBodyRaised = tipperBodyRaised;
    }

    @Override
    public void doWork() {
        System.out.println("Truck started to work");
    }
}
