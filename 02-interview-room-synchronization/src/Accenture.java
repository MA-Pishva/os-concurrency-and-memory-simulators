import java.util.LinkedList;
import java.util.Queue;

public class Accenture {
    private final Personnel personnel;
    private final Volunteer[] volunteers;
    private final String[] volunteerNames;
    private final Status status;
    private final Queue<String> outside;

    public Accenture(int volunteers) {
        this.volunteers = new Volunteer[volunteers];
        this.outside = new LinkedList<>();
        this.personnel = new Personnel();
        this.volunteerNames = getNames();
        setOutside();
        this.status = new Status(outside);
    }

    public void openCompany() {
        readyVolunteers();
        personnelInRoom();
        enterVolunteers();
    }

    private void readyVolunteers() {
        for (int i = 0; i < volunteers.length; i++)
            volunteers[i] = new Volunteer(getNextName(i));
    }

    private void enterVolunteers() {
        for (Volunteer volunteer : volunteers)
            volunteer.start(status);
    }

    private String getNextName(int index) {
        return volunteerNames[index % volunteerNames.length];
    }

    private String[] getNames() {
        String names = "James Mary Robert Patricia John Jennifer Michael Linda David Elizabeth William Barbara Richard Susan Joseph Jessica Thomas Sarah Charles Karen Christopher Lisa Daniel Nancy Matthew Betty Anthony Margaret Mark Sandra Donald Ashley Steven Kimberly Paul Emily Andrew Donna Joshua Michelle Kenneth Carol Kevin Amanda Brian Dorothy George Melissa Timothy Deborah Ronald Stephanie Edward Rebecca Jason Sharon Jeffrey Laura Ryan Cynthia Jacob Kathleen Gary Amy Nicholas Angela Eric Shirley Jonathan Anna Stephen Brenda Larry Pamela Justin Emma Scott Nicole Brandon Helen Benjamin Samantha Samuel Katherine Gregory Christine Alexander Debra Frank Rachel Patrick Carolyn Raymond Janet Jack Catherine Dennis Maria Jerry Heather";
        return names.split(" ");
    }

    private void personnelInRoom() {
        personnel.start(status);
    }

    private void setOutside() {
        for (int i = 0; i < volunteers.length; i++)
            this.outside.add(getNextName(i));
    }
}
