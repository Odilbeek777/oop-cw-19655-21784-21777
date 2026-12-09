# App Subscription Service

Object Oriented Programming (5COSC018C), Coursework, Semester 1, 2026/27

## Chosen product

**App subscription** (a video streaming service). The customer chooses a subscription plan,
adds optional add-ons, chooses a billing period, pays and receives a confirmation.

## Main features

- Choose one of three plans: Basic, Standard or Premium.
- Add optional add-ons to the plan: Ad-free, Offline downloads, Family sharing, Extra storage.
- Undo the last add-on.
- Choose a billing period: Monthly or Annual (20% discount). The two options are mutually exclusive.
- Receive a notification with the updated price after every step.
- Pay by card or e-wallet (payment imitation), or cancel the order.

## Creational design pattern: Factory Method

**Classes:** `PlanCreator` (abstract creator), `BasicPlanCreator`, `StandardPlanCreator`,
`PremiumPlanCreator`; products: `BasicPlan`, `StandardPlan`, `PremiumPlan` (all implement `Subscription`).

**Why:** the application must create different plans depending on the customer's choice.
`PlanCreator` declares the factory method `createPlan()`, and each subclass decides which plan to create.
The rest of the program works only with the abstract types `PlanCreator` and `Subscription`
and never calls `new BasicPlan()` directly. To add a new plan (for example, a Student plan),
we only add a new plan class and a new creator class; the existing code does not change
(Open/Closed Principle).

## Structural design pattern: Decorator

**Classes:** `AddOnDecorator` (abstract decorator, implements `Subscription`), `AdFreeAddOn`,
`OfflineDownloadAddOn`, `FamilySharingAddOn`, `ExtraStorageAddOn`.

**Why:** a customer can add any number of add-ons to any plan, in any combination.
If we used inheritance only, we would need a class for every combination
(`PremiumAdFreePlan`, `PremiumAdFreeOfflinePlan`, ...), which is too many classes.
With Decorator, every add-on wraps the current subscription and adds its own price and name to it,
so add-ons can be stacked at runtime: `new AdFreeAddOn(new FamilySharingAddOn(plan))`.
Because a decorator is also a `Subscription`, the order and the rest of the program
do not know (and do not need to know) whether they work with a plain plan or a plan with add-ons.
The common code (price and description) is written once in `AddOnDecorator`;
each add-on only passes its name and price to the parent constructor.

## Behavioural design pattern: Command

**Classes:** `Command` (interface), `AddAddOnCommand` (concrete command),
`CustomizationInvoker` (invoker, keeps the history), `SubscriptionOrder` (receiver).

**Why:** the application must be able to undo the last add-on.
Every time an add-on is chosen, the invoker creates an `AddAddOnCommand`. Before executing,
the command remembers the subscription as it was, and the invoker puts the command on a stack.
To undo, the invoker takes the last command from the stack and calls `undo()`,
which simply puts the old subscription back into the order. The console menu does not create
decorators itself; it only calls `addAddOn()` and `undo()`.
The command history is also used to stop the same add-on from being added twice.

## Behavioural design pattern: Observer

**Classes:** `OrderObserver` (interface), `OrderNotifier` (subject, keeps the list of observers),
`ConsoleNotification` (concrete observer).

**Why:** the user must get a notification with the current state and price after every step
(plan chosen, add-on added or removed, billing period chosen, order paid or cancelled).
`ConsoleApp` does not print these messages itself; it only calls `notifier.notifyObservers(...)`.
`OrderNotifier` sends the message to every subscribed observer. Today there is one observer that prints
to the console, but a new channel (for example, e-mail or SMS) can be added as a new class that implements
`OrderObserver`, without changing `OrderNotifier` or `ConsoleApp` (Open/Closed Principle).

## Git usernames and student IDs

| Git username | Student ID |
|---|---|
| Odilbeek777 | 19655 |
| Sunniybeliy | 21784 |
| _GITHUB_USERNAME_ | 21777 |

## Notes and assumptions

- All prices are in US dollars and are shown per month; the annual price is 12 months with a 20% discount.
- An order can only be changed while it is in progress. After payment or cancellation it is closed.
- Payment is only an imitation. The demo card has a balance of $500 and the demo e-wallet has $50,
  so a large order paid with the e-wallet fails on purpose; this shows how `PaymentFailedException`
  is handled. The user can then choose another payment method or cancel the order.
- `CardPayment` and `WalletPayment` extend the abstract class `BalancePayment`, which keeps the shared code
  (balance, checks and rounding) in one place.

## How to use

1. Run `Main.java`.
2. Choose a plan by entering its number (1-3).
3. Add add-ons by entering their numbers. Enter 5 to undo the last add-on, or 0 to continue.
4. Choose Monthly (1) or Annual (2) billing.
5. Check the order summary, then place the order (1) or cancel it (2).
6. Choose a payment method: bank card (16-digit number and holder name) or e-wallet (Payme or Click,
   12-digit phone number).
7. After the order, start a new one (1) or exit (2). On exit, the program shows all orders of the session.

Wrong input (letters, numbers out of range, empty text) never stops the program:
it shows an error message and asks again.
