package com.tushar.creational.pattern.factory.abstractfactory;
/**
 * Abstract Factory: Provides an interface for creating families of related objects without specifying there
 * concrete classes.
 *
 * Factory pattern is suitable in Notification system. Notification contains SMSNotification, EmailNotification
 * for this there is Strategy Pattern is also suitable.
 *
 *                     ABSTRACT FACTORY
 *                            |
 *         +------------------+------------------+
 *         |                                     |
 *         v                                     v
 *    <<Abstract>>                          <<Abstract>>
 *       Burger                              GarlicBread
 *         |                                     |
 *      prepare()                             prepare()
 *         |                                     |
 *    +----+-------------+                 +-----+----------------+
 *    |                  |                 |                      |
 *    v                  v                 v                      v
 * BasicBurger    BasicWheatBurger   BasicGarlicBread    BasicWheatGarlicBread
 *    |                  |                 |                      |
 * prepare()          prepare()          prepare()              prepare()
 *
 *
 *                     <<Abstract>>
 *                        Factory
 *                           |
 *               +-----------+-----------+
 *               |                       |
 *               v                       v
 *            Singh                    King
 *               |                       |
 *            create()                 create()
 *            create()                 create()
 * */
interface Burger {
    void prepare();
}
