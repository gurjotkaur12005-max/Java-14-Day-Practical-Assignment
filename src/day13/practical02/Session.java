package day13.practical02;

public class Session {

    String topic;
    String duration;
    String trainer;
    String room;

    public Session(String topic, String duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    public Session(String topic, String duration) {
        this(topic, duration, "Not Assigned", "Not Assigned");
    }

    public Session(String topic) {
        this(topic, "1 hour");
    }

    public void displaySession() {
        System.out.println();
        System.out.println("SESSION DETAILS");
        System.out.println("Topic: " + this.topic);
        System.out.println("Duration: " + this.duration);
        System.out.println("Trainer: " + this.trainer);
        System.out.println("Room: " + this.room);
    }
}