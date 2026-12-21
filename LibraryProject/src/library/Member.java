package library; /* file is located in the library folder */

public class Member { /* this is a blueprint  */
    private static int memberCount = 0;
    private String name; /* only a code inside member can access it directly */
    private int age;
    private String idCard;
    private int borrowedBooks;

    public Member (){ /* public: Main is allowed to use, Member: same name as class; () gives nothing*/
        name = "Unknown";
        age = 0;
        idCard = "0000";
        borrowedBooks = 0;
        memberCount++;
    }
    public Member (String name, int age, String idCard, int borrowedBooks ){ /* () are parameters */
        this.name = name; /* save the given name into this member */
        setAge(age);
        this.idCard = idCard;
        setBorrowedBooks(borrowedBooks);
        memberCount++;
    }
    public String getName(){ /* A getter is a public method that hands the value out. */
    return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        if(age > 0){
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }

    public String getIdCard(){
        return idCard;
    }

    public void setIdCard(String idCard){
        this.idCard = idCard;
    }

    public int getBorrowedBooks(){
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks){
        if( borrowedBooks >= 0 && borrowedBooks <= 3){
            this.borrowedBooks = borrowedBooks;
        } else {
            System.out.println("Invalid number");
        }
    }
    public boolean canBorrow() {
        return borrowedBooks < 3;
    }

    public void borrowBook() {
        if (canBorrow()) {
            borrowedBooks++;
            System.out.println( name + " borrowed a book");
        } else {
            System.out.println("Limit reached");
        }
    }

    public void returnBook(){
        if (borrowedBooks > 0){
            borrowedBooks--;
            System.out.println(name + " returned a book");
        } else {
            System.out.println("not enough book to return");
        }
    }


    public static int getMemberCount() {
        return memberCount;
    }
}
