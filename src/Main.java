void main() {

    Transport[] transports = new Transport[3];
    transports[0] = new Car();
    transports[1] = new Boat();
    transports[2] = new Transport();

    for(int i = 0; i < transports.length; i++)
    {
        transports[i].move();
    }
//-------------------------------------------//
    Animal[] animals = new Animal[]{
            new Dog(),
            new Cat()
    };

    animals[0].name = "Шарик";
    animals[1].name = "Барсик";

    for (Animal animal : animals){
        animal.info();
        animal.sound();
    }
}
