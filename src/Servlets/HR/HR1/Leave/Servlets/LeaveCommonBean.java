package Servlets.HR.HR1.Leave.Servlets;

public class LeaveCommonBean/* implements Comparable<LeaveCommonBean>*/{
	private int id;
	private String name;
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	
	
	/*public String toString(){
		return name;
	}
	@Override
	public int compareTo(LeaveCommonBean o) {
		// TODO Auto-generated method stub
		return name.compareTo(o.getName());
	}*/
}
