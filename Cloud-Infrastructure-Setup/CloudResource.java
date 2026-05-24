public abstract class CloudResource implements Monitorable {

    protected String resourceId;
    protected boolean isActive;

    public CloudResource(String resourceId) {
        this.resourceId = resourceId;
        this.isActive = false;
    }

    public void togglePower() {
        if (isActive) {
            isActive = false;
            System.out.println("Resource [" + resourceId + "] is now OFF");
        } else {
            isActive = true;
            System.out.println("Resource [" + resourceId + "] is now ON");
        }
    }

    public abstract void allocateMemory(int gigabytes);
}
