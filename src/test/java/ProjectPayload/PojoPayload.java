package ProjectPayload;

//import java.util.List;
import java.util.List;
public class PojoPayload {

	 private long uotrfnum;
	    private int totalListing;
	    private int totalSuperUserListing;
	    private long userId;
	    private int sourcecnd;
	    private String month;
	    private int year;
	    private String devName;
	    private int cityCnd;
	    private int projectStatusCnd;
	    private int localityCnd;
	    private long psmrfnum;
		private String availableFrom;
	    private List<ProjectUnit> projectUnitList;
	    private String listingCount;
	    
	    public long getUotrfnum() {
			return uotrfnum;
		}
		public void setUotrfnum(long uotrfnum) {
			this.uotrfnum = uotrfnum;
		}
		public int getTotalListing() {
			return totalListing;
		}
		public void setTotalListing(int totalListing) {
			this.totalListing = totalListing;
		}
		public int getTotalSuperUserListing() {
			return totalSuperUserListing;
		}
		public void setTotalSuperUserListing(int totalSuperUserListing) {
			this.totalSuperUserListing = totalSuperUserListing;
		}
		public long getUserId() {
			return userId;
		}
		public void setUserId(long userId) {
			this.userId = userId;
		}
		public int getSourcecnd() {
			return sourcecnd;
		}
		public void setSourcecnd(int sourcecnd) {
			this.sourcecnd = sourcecnd;
		}
		public String getMonth() {
			return month;
		}
		public void setMonth(String month) {
			this.month = month;
		}
		public int getYear() {
			return year;
		}
		public void setYear(int year) {
			this.year = year;
		}
		public String getDevName() {
			return devName;
		}
		public void setDevName(String devName) {
			this.devName = devName;
		}
		public int getCityCnd() {
			return cityCnd;
		}
		public void setCityCnd(int cityCnd) {
			this.cityCnd = cityCnd;
		}
		public int getProjectStatusCnd() {
			return projectStatusCnd;
		}
		public void setProjectStatusCnd(int projectStatusCnd) {
			this.projectStatusCnd = projectStatusCnd;
		}
		public int getLocalityCnd() {
			return localityCnd;
		}
		public void setLocalityCnd(int localityCnd) {
			this.localityCnd = localityCnd;
		}
		public long getPsmrfnum() {
			return psmrfnum;
		}
		public void setPsmrfnum(long psmrfnum) {
			this.psmrfnum = psmrfnum;
		}
		public String getAvailableFrom() {
			return availableFrom;
		}
		public void setAvailableFrom(String availableFrom) {
			this.availableFrom = availableFrom;
		}
		public List<ProjectUnit> getProjectUnitList() {
			return projectUnitList;
		}
		public void setProjectUnitList(List<ProjectUnit> projectUnitList) {
			this.projectUnitList = projectUnitList;
		}
		public String getListingCount() {
			return listingCount;
		}
		public void setListingCount(String listingCount) {
			this.listingCount = listingCount;
		}

}
