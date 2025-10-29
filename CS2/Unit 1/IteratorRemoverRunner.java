//(c) A+ Computer Science
//www.apluscompsci.com

public class IteratorRemoverRunner
{
    public static void main ( String[] args )
    {
        IteratorRemover remover1 = new IteratorRemover("a b c a b c a a", "a");
        remover1.remove();
        System.out.println(remover1);

        IteratorRemover remover2 = new IteratorRemover("a b c d e f g h i j x x x x x", "x");
        remover2.remove();
        System.out.println(remover2);

        IteratorRemover remover3 = new IteratorRemover("1 2 3 4 5 6 a b c a b c b", "b");
        remover3.remove();
        System.out.println(remover3);
    }
}