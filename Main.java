import persons.*;
import objects.*;
import enums.*;
import exceptions.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        say("                      Лаба 4 по JAVA                ");
        say("               ИСТОРИЯ О ВОЗВРАЩЕНИИ ДЕРЕВНИ               \n\n");
        
        try {
            say("Характеристики персонажей: \n");
            
            //характеристики для лидера
            int leaderHealth = 80 + random.nextInt(41); // 80-120
            Leader leader = new Leader("Вождь", leaderHealth);
            say("Вождь деревни: здоровье - " + leaderHealth);
            
            //характеристики для капитана
            int captainHealth = 70 + random.nextInt(41); // 70-110
            Captain captain = new Captain("Капитан", captainHealth);
            say("Капитан: здоровье - " + captainHealth);
            
            //характеристики для жителя
            int guideHealth = 50 + random.nextInt(41); // 50-90
            LocalGuide guide = new LocalGuide("Местный житель", guideHealth);
            say("Местный житель : здоровье - " + guideHealth);
            
            // кол-во пособников негодяя
            int minionCount = 1 + random.nextInt(4); // 1-4 пособников
            say("Количество пособников: " + minionCount);
            
            // 2 негодяя
            List<Villain> villains = new ArrayList<>();
            
            // негодяй 1
            int mainVillain1Health = 70 + random.nextInt(31);
            villains.add(new Villain("Негодяй 1", mainVillain1Health, true));
            say("Негодяй 1: здоровье - " + mainVillain1Health);
            
            // негодяй 2 
            int mainVillain2Health = 65 + random.nextInt(31);
            villains.add(new Villain("Негодяй 2", mainVillain2Health, true));
            say("Негодяй 2: здоровье - " + mainVillain2Health);
            
            // ахарактеристики пособников
            for (int i = 1; i <= minionCount; i++) {
                int minionHealth = 30 + random.nextInt(31); // 30-60 здоровья
                villains.add(new Villain("Пособник " + i, minionHealth, false));
                say("Пособник " + i + ": здоровье - " + minionHealth);
            }
            
            // Оружие со случайным кол-вом патронов
            List<Weapon> weapons = new ArrayList<>();
            int gunCount = 3; // Всегда 3 ружья из условия лабы
            say("\n\nОружие героев: \n");
            
            for (int i = 1; i <= gunCount; i++) {
                int ammo = 3 + random.nextInt(6); // 3-8 патронов
                weapons.add(new Weapon("Ружье " + i, WeaponType.GUN, ammo));
                say("Ружье " + i + ": патроны = " + ammo);
            }

            say("\n═════════════════════════════════════════════════");
            say("              НАЧАЛО. ПЛАНИРОВАНИЕ\n");
            
            leader.speak("Так к делу, господа! Вот вам три ружья, вот порох и патроны.");
            leader.speak("Теперь говорите, что по вашему следует нам предпринять?");
            
            leader.speak("По моему мнению, нам надо действовать решительно.");
            leader.speak("Подкрадемся к ним, пока они спят, и нападем на них, предоставив Богу решить, кому быть убитым нашими выстрелами.");
            leader.speak("Если же те, которые останутся живы, сдадутся, их можно будет пощадить.");
            
            captain.speak("Я сомневаюсь... Мне не хотелось бы проливать столько крови...");
            captain.speak("Но если эти двое неисправимых негодяев, поднявших мятеж на корабле, ускользнут...");
            captain.speak("Или вернутся на корабль, потому что они привезут сюда весь экипаж и перебьют всех нас...");
            
            // Шанс согласия капитана зависит от его здоровья
            double captainAgreeChance = 0.7 + (captainHealth - 70.0) / 100.0; // 70% + (0-40%)
            if (captainHealth > 90) captainAgreeChance += 0.1;
            
            if (random.nextDouble() > captainAgreeChance) {
                captain.speak("Нет, это слишком рискованно. Я не могу участвовать.");
                say("\n✗ Капитан отказался от миссии!");
                return;
            }
            
            captain.speak("Значит тем более необходимо принять ваш совет - это единственное средство спастись!");
            captain.speak("Хорошо, я согласен! Действуйте как знаете.");
            
            captain.acceptWeapons(weapons);
            
            // КТО ПОВЕДЕТ
            say("\n                   ВЫБОР ПУТИ\n");
            say("1. Я, как вождь, поведу капитана и его людей сам");
            say("2. Попросить местного жителя провести нас");
            say("\nКто поведет? (1 или 2): ");
            
            int choice;
            try {
                choice = scanner.nextInt();
                if (choice != 1 && choice != 2) {
                    say("Некорректный выбор. Выбираю случайно...");
                    choice = random.nextInt(2) + 1;
                }
            } catch (InputMismatchException e) {
                say("Некорректный ввод. Выбираю случайно...");
                choice = random.nextInt(2) + 1;
                scanner.next();
            }
            
            boolean reachedVillage;
            System.out.println();
            
            // Шанс успеха зависит от характеристик проводника
            if (choice == 1) {
                say(">>> Я веду капитана и его людей через знакомые тропы...");
                // Если вождь ведет, шанс зависит от его здоровья
                double successChance = 0.9 + (leaderHealth - 80.0) / 200.0; // 90% + (0-20%)
                reachedVillage = random.nextDouble() < successChance;
                
                if (!reachedVillage) {
                    say("Несмотря на знание местности, мы немного заблудились...");
                }
                
            } else {
                // Если местный житель ведет, шанс зависит от его здоровья
                leader.speak("Прошу местного жителя провести по тропам до деревни.");
                
                double guideSuccessChance = 0.6 + (guideHealth - 50.0) / 100.0; // 60% + (0-40%)

                reachedVillage = random.nextDouble() < guideSuccessChance;
                
                if (reachedVillage) {
                    guide.speak("Я проведу вас к ним, пока они спят...");
                    say("Местный житель уверенно ведет группу по тропам.");
                } else {
                    guide.speak("Ой, кажется, я немного забыл дорогу...");
                    say("Мы заблудились! Проходит много времени...");
                }
            }
            
            if (!reachedVillage) {
                // Если заблудились, негодяи успевают завербовать команду
                say("\n✗ Негодяи использовали это время!");
                say("Они убежали на корабль и завербовали команду!");
                badEnding(leader, captain, villains, random);
                return;
            }
            
            say("\n═════════════════════════════════════════════════");
            say("                     АТАКА\n");
            
            say("Мы подкрадываемся к спящим негодяям...");
            say("Капитан дает сигнал к атаке!\n");
            
            // Локальный класс для анализа боя
            class BattleResult {
                int killed = 0;
                int mainVillainsKilled = 0;
                List<Villain> survivors = new ArrayList<>();
                
                void analyze(List<Villain> allVillains) {
                    for (Villain v : allVillains) {
                        if (!v.isAlive()) {
                            killed++;
                            if (v.isMain()) mainVillainsKilled++;
                        } else {
                            survivors.add(v);
                        }
                    }
                }
            }
            
            // Симуляция атаки: шанс попадания зависит от здоровья капитана
            say("Раздаются выстрелы...");
            
            // Базовый шанс попадания зависит от здоровья капитана
            double baseHitChance = 0.7 + (captainHealth - 70.0) / 100.0; // 70% + (0-40%)

            for (Villain villain : villains) {
                // Шанс убить негодяя зависит от его здоровья
                double killChance = baseHitChance;
                
                // Чем больше здоровья у негодяя, тем сложнее его убить
                killChance -= (villain.getHealth() / 200.0);
                
                // Главные негодяи сложнее
                if (villain.isMain()) {
                    killChance -= 0.15;
                }
                
                if (random.nextDouble() < killChance) {
                    // Урон зависит от здоровья капитана
                    int damage = 40 + random.nextInt(20) + (captainHealth / 10);
                    villain.takeDamage(damage);
                    if (!villain.isAlive()) {
                        say("  ✗ " + villain.getName() + " убит!");
                    } else {
                        say("  ⚠ " + villain.getName() + " ранен!");
                    }
                } else {
                    say("  ○ Промах по " + villain.getName());
                }
            }
            
            BattleResult result = new BattleResult();
            result.analyze(villains);
            
            say("\n                  ИТОГИ АТАКИ");
            say("Убито негодяев: " + result.killed + " из " + villains.size());
            say("Главных негодяев убито: " + result.mainVillainsKilled + " из 2");
            
            // ========== ПРОВЕРКА УСЛОВИЙ ==========
            // Если оба главных негодяя мертвы - берем в плен (хороший финал)
            if (result.mainVillainsKilled == 2) {
                say("\n✓ Оба главных негодяя убиты!");
                say("Оставшиеся негодяи сдаются и берутся в плен.");
                
                for (Villain villain : result.survivors) {
                    villain.speak("Сдаюсь! Пощадите!");
                }
                
                goodEnding(leader, captain);
                
            } else {
                say("\n✗ Главные негодяи выжили!");
                say("Они пытаются сбежать на корабль...");
                
                boolean anyoneEscaped = false;
                for (Villain villain : villains) {
                    if (villain.isAlive() && villain.isMain()) {
                        // Шанс побега зависит от здоровья негодяя
                        double escapeChance = 0.3 + (villain.getHealth() / 200.0);
                        if (random.nextDouble() < escapeChance) {
                            if (villain.tryToEscape()) {
                                anyoneEscaped = true;
                            }
                        }
                    }
                }
                
                if (anyoneEscaped) {
                    say("\n✗ Негодяям удалось сбежать на корабль!");
                    say("Они вербуют оставшуюся команду!");
                    badEnding(leader, captain, villains, random);
                } else {
                    // Даже если главные выжили, но не сбежали - можно взять в плен
                    say("\n✓ Негодяям не удалось сбежать! Они взяты в плен.");
                    
                    for (Villain villain : villains) {
                        if (villain.isAlive()) {
                            villain.speak("Сдаюсь! Не стреляйте!");
                        }
                    }
                    
                    goodEnding(leader, captain);
                }
            }
            
        } catch (Exception e) {
            say("\n✗ Произошла ошибка: " + e.getMessage());
        } finally {
            scanner.close();
            
            // Демонстрация исключений
            demonstrateException();
            
            say("\n\n                КОНЕЦ ИСТОРИИ                       \n");
        }
    }
    
    private static void goodEnding(Leader leader, Captain captain) {
        say("\n═════════════════════════════════════════════════");
        say("                 ХОРОШИЙ ФИНАЛ\n");
        say("Деревня торжественно возвращена мне");
        captain.speak("Задание выполнено! Мы возвращаемся на корабль.");
        say("Капитан уплывает со своей командой, оставив деревню вождю.");
        
        // Выводим статистику хорошего финала
        say("\n✓ Задание выполнена успешно!");
        say("✓ Деревня освобождена от негодяев");
        say("✓ Капитан и его команда уплывают с победой");
    }

    // Добавьте внутрь класса Main
    private static void say(String text) {
    System.out.println(text);
    try { Thread.sleep(600); } catch (InterruptedException e) { }
    }

    private static void badEnding(Leader leader, Captain captain, List<Villain> villains, Random random) {
        say("\n═════════════════════════════════════════════════");
        say("                  ПЛОХОЙ ФИНАЛ \n");
        say("Негодяи возвращаются с подкреплением с корабля...");
        leader.speak("Они привезли сюда весь экипаж и перебьют всех нас!");
        
        // Шансы смерти зависят от здоровья персонажей
        double leaderDeathChance = 0.6 - (leader.getHealth() / 400.0); // Чем здоровее, тем меньше шанс
        double captainDeathChance = 0.5 - (captain.getHealth() / 400.0);
        
        if (random.nextDouble() < leaderDeathChance) {
            leader.takeDamage(100);
            say("✗ " + leader.getName() + " убит!");
        } else {
            int damage = 20 + random.nextInt(30);
            leader.takeDamage(damage);
            say("⚠ " + leader.getName() + " ранен (" + damage + " урона), но выжил!");
        }
        
        if (random.nextDouble() < captainDeathChance) {
            captain.takeDamage(100);
            say("✗ " + captain.getName() + " убит!");
        } else {
            int damage = 15 + random.nextInt(25);
            captain.takeDamage(damage);
            say("⚠ " + captain.getName() + " ранен (" + damage + " урона), но смог сбежать!");
        }
        
        say("\n✗✗✗ У негодяев теперь и деревня и корабль! ✗✗✗");
    }
    
    // Метод для демонстрации исключения (требование лабы)
    private static void demonstrateException() {
        say("\n═════════════════════════════════════════════════");
        say("             ДЕМОНСТРАЦИЯ ИСКЛЮЧЕНИЙ\n");
        
        try {
            Weapon emptyWeapon = new Weapon("пустом ружье", WeaponType.GUN, 0);
            emptyWeapon.fire();
        } catch (NoAmmunitionException e) {
            say("1. Проверяемое исключение: " + e.getMessage());
        }
        
        try {
            List<String> list = null;
            list.add("тест"); // NullPointerException
        } catch (NullPointerException e) {
            say("2. Непроверяемое исключение: NullPointerException");
        }
        
        try {
            int[] arr = new int[3];
            arr[5] = 10; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            say("3. Непроверяемое исключение: ArrayIndexOutOfBoundsException");
        }
    }
}