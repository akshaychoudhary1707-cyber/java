import java.util.ArrayList;
public class remove_duplicates_using_arrayList {
    public static void main(String[] args){
        ArrayList<Integer> a=new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(2);
        a.add(1);
        System.out.print("Original ArrayList: ");
        for(int i=0;i<a.size();i++){
            System.out.print(a.get(i)+" ");
        }
        ArrayList<Integer> b=new ArrayList<>();
        for(int i=0;i<a.size();i++){
            if(!b.contains(a.get(i))){
                b.add(a.get(i));
            }
        }
        System.out.print("\nArray without dupication: ");
        for(int i=0;i<b.size();i++){
            System.out.print(b.get(i)+" ");
        }
    }
}
