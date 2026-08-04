public class Q6_EmployeePortalPublic {
    public int[] ids;
    public String[] names;
    public String[] depts;

    Q6_EmployeePortalPublic(int[] ids, String[] names, String[] depts, int n){
        this.ids=new int[n];
        this.names=new String[n];
        this.depts=new String[n];
        for(int i=0;i<n;i++){
            this.ids[i]=ids[i];
        }
        for(int i=0;i<n;i++){
            this.names[i]=names[i];
        }
        for(int i=0;i<n;i++){
            this.depts[i]=depts[i];
        }
    }
}
