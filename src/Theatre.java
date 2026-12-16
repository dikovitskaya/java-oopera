import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {
        Actor actor1 = new Actor("Елена", "Орлова", Gender.FEMALE, 160);
        Actor actor2 = new Actor("Владислав", "Иванов", Gender.MALE, 190);
        Actor actor3 = new Actor("Олег", "Петров", Gender.MALE, 180);

        Director director1 = new Director("Михаил", "Селезнев", Gender.MALE, 65);
        Director director2 = new Director("Ольга", "Полещук", Gender.FEMALE, 87);

        String musicAuthor = "Aлексей Чайковский";
        String choreographer = "Алена Водонаева";

        Show show = new Show("Белоснежка", 120, director1, new ArrayList<>());
        Opera opera = new Opera("Опера", 40, director1, new ArrayList<>(),
                musicAuthor, "Либретто оперы", 30);
        Ballet ballet = new Ballet("Лебединое озеро", 20, director2,
                new ArrayList<>(), musicAuthor, "Либретто балета", choreographer);

        show.addActor(actor2);
        show.addActor(actor3);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor2);

        show.printActorList();
        System.out.println("____________________");
        opera.printActorList();
        System.out.println("____________________");
        ballet.printActorList();
        System.out.println("____________________");

        opera.replaceActor(actor1, "Иванов");
        opera.printActorList();
        System.out.println("____________________");

        ballet.replaceActor(actor3, "Лукьянчук");
        ballet.printActorList();
        System.out.println("____________________");
        opera.printLibrettoText();
        ballet.printLibrettoText();

    }
}
