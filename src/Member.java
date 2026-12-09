/**
 * Represents a library member.
 */
public class Member {
    private String memberId;
    private String name;
    private String email;

    public Member(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    /** Serializes this member into a single pipe-delimited line for file storage. */
    public String toFileLine() {
        return memberId + "|" + name + "|" + email;
    }

    /** Rebuilds a Member from a pipe-delimited line read from file. */
    public static Member fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        return new Member(parts[0], parts[1], parts[2]);
    }

    @Override
    public String toString() {
        return String.format("%-8s %-20s %s", memberId, name, email);
    }
}
