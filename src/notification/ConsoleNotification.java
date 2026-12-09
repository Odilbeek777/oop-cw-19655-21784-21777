package notification;

public class ConsoleNotification implements OrderObserver {
    private String channelName;

    public ConsoleNotification(String channelName) {
        this.channelName = channelName;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        if (channelName == null || channelName.isBlank()) {
            System.out.println("Error: channel name cannot be empty ");
        } else {
            this.channelName = channelName;
        }
    }

    @Override
    public void update(String message) {
        System.out.println("[" + channelName + " notification] " + message);
    }
}
