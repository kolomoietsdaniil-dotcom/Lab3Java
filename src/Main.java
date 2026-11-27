import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Task 1 (Inheritance of Place)");
            System.out.println("Task 2 (Abstract Pair)");
            System.out.println("Task 3 (Interface Pair)");
            System.out.println("0. Exit");
            System.out.print("Choice action: ");

            if (!scanner.hasNext()) {
                System.out.print("Input number! ");
                System.out.println();
                scanner.nextInt();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    task1(scanner);
                    break;
                case 2:
                    task2(scanner);
                    break;
                case 3:
                    task3(scanner);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }

    public static void task1(Scanner scanner) {
        Place[] places = new Place[4];

        System.out.println("Input coordinates of Place: ");
        String place_coord = scanner.next();
        places[0] = new Place(place_coord);

        System.out.println("Input coordinates center of Area: ");
        String area_coord = scanner.next();
        System.out.println("Input value of Area: ");
        double area_value = scanner.nextDouble();
        places[1] = new Area(area_coord, area_value);

        System.out.println("Input coordinates of City: ");
        String city_coord = scanner.next();
        System.out.println("Input population of City: ");
        int city_population = scanner.nextInt();
        places[2] = new City(city_coord, city_population);

        System.out.println("Input coordinates of Metropolis: ");
        String metropolis_coord = scanner.next();
        System.out.println("Input population of Metropolis: ");
        int metropolis_population = scanner.nextInt();
        System.out.println("Input area of agglomeration of Metropolis: ");
        double area_of_metropolis_value = scanner.nextDouble();
        places[3] = new Metropolis(metropolis_coord, metropolis_population, area_of_metropolis_value);

        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                System.out.println("Show() Place");
            } else if (i == 1) {
                System.out.println("Show() Area");
            } else if (i == 2) {
                System.out.println("Show() City");
            } else {
                System.out.println("Show() Metropolis");
            }
            places[i].Show();

        }
    }

    public static void task2(Scanner scanner) {
        Pair[] pairs = new Pair[4];

        // Money

        System.out.println("Input first object of Money");
        System.out.println("Input amount of Gryvnia: ");
        long gryvnia = scanner.nextLong();
        System.out.println("Input amount of Kop: ");
        long kop = scanner.nextLong();
        pairs[0] = new Money(gryvnia, kop);

        System.out.println("Input second object of Money");
        System.out.println("Input amount of Gryvnia: ");
        gryvnia = scanner.nextLong();
        System.out.println("Input amount of Kop: ");
        kop = scanner.nextLong();
        pairs[1] = new Money(gryvnia, kop);

        System.out.println("Action Add with Money objects: ");
        System.out.println(pairs[0].Add(pairs[1]));
        System.out.println("Action Sub with Money objects: ");
        System.out.println(pairs[0].Sub(pairs[1]));
        System.out.println("Action Mult with Money object: ");
        System.out.println("Input n: ");
        int n = scanner.nextInt();
        System.out.println(pairs[0].Mult(n));
        System.out.println("Action Div with Money object: ");
        System.out.println("Input n: ");
        n = scanner.nextInt();
        System.out.println(pairs[0].Div(n));
        System.out.println("Action with Money objects (toString first object):  ");
        System.out.println(pairs[0]);
        System.out.println("Action with Money objects (equals):  ");
        System.out.println(pairs[0].equals(pairs[1]));

        // Fraction
        System.out.println("Input first object of Fraction");
        System.out.print("Input amount of numerator: ");
        long numerator = scanner.nextLong();
        System.out.print("Input amount of denominator: ");
        long denominator = scanner.nextLong();
        pairs[2] = new Fraction(numerator, denominator);

        System.out.println("Input second object of Fraction");
        System.out.println("Input amount of numerator: ");
        numerator = scanner.nextLong();
        System.out.println("Input amount of denominator: ");
        denominator = scanner.nextLong();
        pairs[3] = new Fraction(numerator, denominator);

        System.out.println("Action Add with Fraction objects: ");
        System.out.println(pairs[2].Add(pairs[3]));
        System.out.println("Action Sub with Fraction objects: ");
        System.out.println(pairs[2].Sub(pairs[3]));
        System.out.println("Action Mult with Fraction object: ");
        System.out.println("Input n: ");
        n = scanner.nextInt();
        System.out.println(pairs[2].Mult(n));
        System.out.println("Action Div with Fraction object: ");
        System.out.println("Input n: ");
        n = scanner.nextInt();
        System.out.println(pairs[2].Div(n));
        System.out.println("Action with Fraction objects (toString first object):  ");
        System.out.println(pairs[2]);
        System.out.println("Action with Fraction objects (equals):  ");
        System.out.println(pairs[2].equals(pairs[3]));

    }

    public static void task3(Scanner scanner) {
        IPair[] Іpairs = new IPair[4];

        System.out.println("Input first object of ІMoney");
        System.out.println("Input amount of Gryvnia: ");
        long gryvnia = scanner.nextLong();
        System.out.println("Input amount of Kop: ");
        long kop = scanner.nextLong();
        Іpairs[0] = new MoneyI(gryvnia, kop);

        System.out.println("Input second object of IMoney");
        System.out.println("Input amount of Gryvnia: ");
        gryvnia = scanner.nextLong();
        System.out.println("Input amount of Kop: ");
        kop = scanner.nextLong();
        Іpairs[1] = new MoneyI(gryvnia, kop);

        System.out.println("Action IAdd with IMoney objects: ");
        System.out.println(Іpairs[0].IAdd(Іpairs[1]));
        System.out.println("Action ISub with IMoney objects: ");
        System.out.println(Іpairs[0].ISub(Іpairs[1]));
        System.out.println("Action IMult with IMoney object: ");
        System.out.println("Input n: ");
        int n = scanner.nextInt();
        System.out.println(Іpairs[0].IMult(n));
        System.out.println("Action IDiv with IMoney object: ");
        System.out.println("Input n: ");
        n = scanner.nextInt();
        System.out.println(Іpairs[0].IDiv(n));
        System.out.println("Action with IMoney objects (toString first object):  ");
        System.out.println(Іpairs[0]);
        System.out.println("Action with IMoney objects (equals):  ");
        System.out.println(Іpairs[0].equals(Іpairs[1]));

        // Fraction
        System.out.println("Input first object of IFraction");
        System.out.print("Input amount of numerator: ");
        long numerator = scanner.nextLong();
        System.out.print("Input amount of denominator: ");
        long denominator = scanner.nextLong();
        Іpairs[2] = new FractionI(numerator, denominator);

        System.out.println("Input second object of IFraction");
        System.out.println("Input amount of numerator: ");
        numerator = scanner.nextLong();
        System.out.println("Input amount of denominator: ");
        denominator = scanner.nextLong();
        Іpairs[3] = new FractionI(numerator, denominator);

        System.out.println("Action IAdd with IFraction objects: ");
        System.out.println(Іpairs[2].IAdd(Іpairs[3]));
        System.out.println("Action ISub with IFraction objects: ");
        System.out.println(Іpairs[2].ISub(Іpairs[3]));
        System.out.println("Action IMult with IFraction object: ");
        System.out.println("Input n: ");
        n = scanner.nextInt();
        System.out.println(Іpairs[2].IMult(n));
        System.out.println("Action Div with IFraction object: ");
        System.out.println("Input n: ");
        n = scanner.nextInt();
        System.out.println(Іpairs[2].IDiv(n));
        System.out.println("Action with IFraction objects (toString first object):  ");
        System.out.println(Іpairs[2]);
        System.out.println("Action with IFraction objects (equals):  ");
        System.out.println(Іpairs[2].equals(Іpairs[3]));

    }

}

    class Place {
        private String coord;

        public Place() {

            coord = "00.00.00.00";
        }

        public Place(String coord) {
            this.coord = coord;

        }

        public void Show() {
            System.out.println("Coordinates of place: " + this.coord);
        }

    }

    class Area extends Place {
        private double Area_value;

        public Area() {
            Area_value = 0.000;

        }

        public Area(String coord, double Area_value) {
            super(coord);
            this.Area_value = Area_value;

        }

        @Override
        public void Show() {
            super.Show();
            System.out.println("Value of area: " + this.Area_value);

        }
    }

    class City extends Place {
        private int population;

        public City() {
            population = 0;
        }

        public City(String coord, int population) {
            super(coord);
            this.population = population;
        }

        @Override
        public void Show() {
            super.Show();
            System.out.println("Population: " + this.population);

        }
    }

    class Metropolis extends City {
        private double agglomerationArea;

        public Metropolis() {
            agglomerationArea = 0.0;

        }

        public Metropolis(String coord, int population, double agglomerationArea) {
            super(coord, population);
            this.agglomerationArea = agglomerationArea;

        }

        @Override
        public void Show() {
            super.Show();
            System.out.println("Area of aglomeration: " + this.agglomerationArea);
        }
    }

    // Task2

    abstract class Pair {
        protected long first;
        protected long second;

        public abstract Pair Add(Pair other);

        public abstract Pair Sub(Pair other);

        public abstract Pair Mult(int n);

        public abstract Pair Div(int n);

        public Pair() {
            first = 0;
            second = 0;
        }

        public Pair(long first, long second) {
            first = this.first;
            second = this.second;
        }
    }

    class Money extends Pair {

        private long toValue() {
            long result = this.first * 100 + this.second;
            return result;
        }

        public Money() {
            first = 0;
            second = 0;
        }

        public Money(long gryvny, long kop) {
            this.first = gryvny;
            this.second = kop;
            long total = toValue();
            first = toGryvny(total);
            second = toKop(total);

        }

        public long toGryvny(long amount) {
            long resultGRV = amount / 100;
            return resultGRV;
        }

        public long toKop(long amount) {
            long resultKOP = amount % 100;
            return resultKOP;
        }

        @Override
        public Pair Add(Pair other) {
            long first_part = this.toValue();
            long second_part = other.first * 100 + other.second;
            long sum = first_part + second_part;
            return new Money(toGryvny(sum), toKop(sum));
        }

        @Override
        public Pair Sub(Pair other) {
            long first_part = this.toValue();
            long second_part = other.first * 100 + other.second;
            long result = first_part - second_part;
            return new Money(toGryvny(result), toKop(result));
        }

        @Override
        public Pair Mult(int n) {
            long first_part = this.toValue();
            long result = first_part * n;
            return new Money(toGryvny(result), toKop(result));
        }

        @Override
        public Pair Div(int n) {
            if (n == 0) {
                throw new ArithmeticException("Division by zero");
            }
            long first_part = this.toValue();
            long result = first_part / n;
            return new Money(toGryvny(result), toKop(result));
        }

        @Override
        public String toString() {
            return "First: " + first + "grn" + "\n" + "Second: " + second + "kop" + "\n";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Money other = (Money) obj;
            return this.first == other.first && this.second == other.second;
        }
    }

    class Fraction extends Pair {

        public Fraction() {
            first = 0;
            second = 1;

        }

        public Fraction(long first, long second) {
            this.first = first;
            if (second == 0) {
                System.out.println("Must be not 0");
                System.out.println("1 set like dafault");
                this.second = 1;
            } else {
                this.second = second;
            }
        }

        @Override
        public String toString() {
            return " " +  first + "\n" + "---" + "\n" + " " + second;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Fraction other = (Fraction) obj;
            return this.first * other.second == other.first * this.second;
        }

        @Override
        public Pair Add(Pair other) {
            long first_part = this.first * other.second + this.second * other.first;
            long second_part = this.second * other.second;
            return new Fraction(first_part, second_part);
        }

        @Override
        public Pair Sub(Pair other) {
            long first_part = this.first * other.second - this.second * other.first;
            long second_part = this.second * other.second;
            return new Fraction(first_part, second_part);
        }

        @Override
        public Pair Mult(int n) {
            long first_part = this.first * n;
            return new Fraction(first_part, this.second);
        }

        @Override
        public Pair Div(int n) {
            if (n == 0) {
                throw new ArithmeticException("Division by zero");
            }
            long second_part = this.second * n;
            return new Fraction(this.first, second_part);
        }
    }

    interface IPair {
        long getFirst();

        long getSecond();


        IPair IAdd(IPair other);

        IPair ISub(IPair other);

        IPair IMult(int n);

        IPair IDiv(int n);

    }

    class MoneyI implements IPair {
        private long first;
        private long second;

        @Override
        public long getFirst() {
            return first;
        }

        @Override
        public long getSecond() {
            return second;
        }

        private long toValue() {
            long result = this.first * 100 + this.second;
            return result;
        }

        public MoneyI() {
            first = 0;
            second = 0;
        }

        public MoneyI(long gryvny, long kop) {
            this.first = gryvny;
            this.second = kop;
            long total = toValue();
            first = toGryvnyI(total);
            second = toKopI(total);

        }

        public long toGryvnyI(long amount) {
            long resultGRV = amount / 100;
            return resultGRV;
        }

        public long toKopI(long amount) {
            long resultKOP = amount % 100;
            return resultKOP;
        }

        @Override
        public IPair IAdd(IPair other) {
            long first_part = this.toValue();
            long second_part = other.getFirst() * 100 + other.getSecond();
            long sum = first_part + second_part;
            return new MoneyI(toGryvnyI(sum), toKopI(sum));
        }

        @Override
        public IPair ISub(IPair other) {
            long first_part = this.toValue();
            long second_part = other.getFirst() * 100 + other.getSecond();
            long result = first_part - second_part;
            return new MoneyI(toGryvnyI(result), toKopI(result));
        }

        @Override
        public IPair IMult(int n) {
            long first_part = this.toValue();
            long result = first_part * n;
            return new MoneyI(toGryvnyI(result), toKopI(result));
        }

        @Override
        public IPair IDiv(int n) {
            if (n == 0) {
                throw new ArithmeticException("Division by zero");
            }
            long first_part = this.toValue();
            long result = first_part / n;
            return new MoneyI(toGryvnyI(result), toKopI(result));
        }

        @Override
        public String toString() {
            return "First: " + first + "grn" + "\n" + "Second: " + second + "kop" + "\n";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            MoneyI other = (MoneyI) obj;
            return this.first == other.getFirst() && this.second == other.getSecond();
        }

    }

    class FractionI implements IPair {
        private long first;
        private long second;

        @Override
        public long getFirst() {
            return first;
        }

        @Override
        public long getSecond() {
            return second;
        }

        public FractionI() {
            first = 0;
            second = 1;

        }

        public FractionI(long first, long second) {
            this.first = first;
            if (second == 0) {
                System.out.println("Must be not 0");
                System.out.println("1 set like dafault");
                this.second = 1;
            } else {
                this.second = second;
            }
        }

        @Override
        public String toString() {
            return " " +  first + "\n" + "---" + "\n" + " " + second;
        }


        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            FractionI other = (FractionI) obj;
            return this.first * other.getSecond() == other.getFirst() * this.second;
        }

        @Override
        public IPair IAdd(IPair other) {
            long first_part = this.first * other.getSecond() + this.second * other.getFirst();
            long second_part = this.second * other.getSecond();
            return new FractionI(first_part, second_part);
        }

        @Override
        public IPair ISub(IPair other) {
            long first_part = this.first * other.getSecond() - this.second * other.getFirst();
            long second_part = this.second * other.getSecond();
            return new FractionI(first_part, second_part);
        }

        @Override
        public IPair IMult(int n) {
            long first_part = this.first * n;
            return new FractionI(first_part, this.second);
        }

        @Override
        public IPair IDiv(int n) {
            if (n == 0) {
                throw new ArithmeticException("Division by zero");
            }
            long second_part = this.second * n;
            return new FractionI(this.first, second_part);
        }
    }







