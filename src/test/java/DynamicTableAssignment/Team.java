package DynamicTableAssignment;

public class Team {

	private String pos;
	private String team;
	private double nrr;
	private int pts;

	public Team(String pos, String team, double nrr, int pts) {
		super();
		this.pos = pos;
		this.team = team;
		this.nrr = nrr;
		this.pts = pts;
	}

	public String getPos() {
		return pos;
	}

	public void setPos(String pos) {
		this.pos = pos;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public double getNrr() {
		return nrr;
	}

	public void setNrr(double nrr) {
		this.nrr = nrr;
	}

	public int getPts() {
		return pts;
	}

	public void setPts(int pts) {
		this.pts = pts;
	}

	@Override
	public String toString() {
		return "Team [pos=" + pos + ", team=" + team + ", nrr=" + nrr + ", pts=" + pts + "]";
	}

}
