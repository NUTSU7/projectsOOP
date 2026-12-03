# Laboratory Report: The Car Station
**Student: Bivol Liviu FAF-253**\
**Programming language: Kotlin (Gradle)**

# 1. Interfaces
**List your interfaces and their implementations.**
- `Queue<T>` - `CircularQueue`, `GrowingQueue`, `LinkedQueue`
- `CarReader` - `LinesCarReader`, `JsonCarReader`
- `Refuelable` - `ElectricStation`, `GasStation`
- `Dineable` - `PeopleDinner`, `RobotDinner`, `NoDinner`
- `Sink` - `ConsoleSink`, `FileSink`, `MultiSink`, `AsyncSink`
- `Formatter` - `PatternFormatter`, `JsonFormatter`

**Pick one call, for example sink.write(line) or queue.dequeue(). Which method runs? When is that decided?**
- I picked `queue.dequeue()` from `CarStation`.
```kotlin
fun serveCars() {
    while (!queue.isEmpty()) {
        val car = queue.dequeue()
        if (car.isDining) dining.serveDinner(car)
        fuel.refuel(car)
    }
    log.info("Station $name: all cars served")
}
```
- `CarStation` only knows it has a `Queue<Car>`. Which `dequeue()` runs depends on the real object inside it, so it can be the one from `CircularQueue`, `GrowingQueue` or `LinkedQueue`.
- It is decided at runtime, when the call happens. The object itself is created earlier from the string in the config file, so for `north = ELECTRIC PEOPLE circular 8` it runs the `dequeue()` of `CircularQueue`.

**Where are the concrete classes chosen? Is there any other place that knows them?**
- They are chosen in the factories: `StationFactory` (queues, fuel, restaurant), `carReaderFrom` (car reader) and `LoggerFactory` (formatter, sinks).
```kotlin
"circular" -> CircularQueue(positive(station, capacity))
"linked"   -> LinkedQueue()
```
- Yes, one other place knows them, the second constructor of `Logger`.
```kotlin
constructor(name: String): this(name, PatternFormatter(), ConsoleSink()) {
}
```

# 2. Null Object
**Show the code with null checks, and the code with NoDining.**
- With null checks a station without a restaurant would have `dining: Dineable?` and basically every use of it has to check for null.
```kotlin
class CarStation(..., private val dining: Dineable?) {

    fun canServe(car: Car): Boolean =
        fuel.accepts(car.type) && (!car.isDining || (dining != null && dining.accepts(car.passengers)))

    fun serveCars() {
        ...
        if (car.isDining) dining?.serveDinner(car)
```
- With the null object (in my code it is called `NoDinner`):
```kotlin
object NoDinner : Dineable {
    override fun accepts(passangers: Passangers) = false
    override fun serveDinner(car: Car) = Unit
}
```
```kotlin
fun canServe(car: Car): Boolean =
    fuel.accepts(car.type) && (!car.isDining || dining.accepts(car.passengers))
```

**What changed?**
- `dining` is never null, so there are no null checks in `CarStation`. A station without a restaurant is just a station with a restaurant that accepts nobody.
- Because `accepts` returns `false`, dining cars are never sent to that station. So `serveDinner` of `NoDinner` doesnt really get called, but it has to exist because of the interface.
- It is an `object` since it has no state, so one instance is enough for all stations.

**Where else could you use the same idea?**
- In the logger, a `NoSink` which does nothing in `write` could be used to turn off logging without any `if`.

# 3. Exceptions
**Which exceptions did you write? Where are they thrown, where caught?**

| Exception | Thrown | Caught |
|---|---|---|
| `QueueFullException` | `CircularQueue.enqueue` | not caught, `Dispatcher` checks `isFull()` first |
| `QueueEmptyException` | `dequeue` of all 3 queues | not caught, `serveCars` checks `isEmpty()` first |
| `InvalidCarException` | `LinesCarReader`, `JsonCarReader` | in `readAll` of the same reader |
| `NoStationException` | `Dispatcher.dispatch` | in `main` |
| `ConfigException` | `Config`, `LoggerFactory`, `StationFactory`, `carReaderFrom`, `main` | in `main` |

**Empty dequeue: exception or null? Why?**
- Exception. Calling `dequeue()` on an empty queue is a mistake in the code, so I want it to be loud.
- With null I would have to check for null after every `dequeue()`, and if I forget it the problem shows up somewhere else later. Also `dequeue()` can return just `T` this way.
```kotlin
override fun dequeue(): T {
    val first = head ?: throw QueueEmptyException("queue is empty")
```

**Which problems stop the program, and which are only logged? Why?**
- Only logged: a broken car, a car with no station and a broken station line. These are problems with only one car or one station, so the rest can still be served.
```kotlin
try {
    dispatcher.dispatch(car)
} catch (e: NoStationException) {
    log.error(e.message ?: "no station")
    unserved++
}
```
- A full station is not an error, it is only a warning and the dispatcher tries the next one.
- Stops the program: no config path, config file not found, bad log settings, missing `input` or `serve.every`. Without these the program doesn't know what to do, so it prints `Config error` and exits with code 1.
# 4. Results
**A table: seed, --chaos, config, and your stats next to stats.json.**
- Seed `42`, `--chaos 5`, lines format (`cars.txt`). I used the configs as `.json` files because my `Config` reads JSON.
- My program doesn't print the stats at the end, so I counted them from the log files.

| Stat | stats.json | stations-good.json | stations-broken.json |
|---|---|---|---|
| TOTAL | 35 | 35 | 35 |
| REJECTED | 5 | 5 | 5 |
| ELECTRIC served | 15 | 15 | 2 |
| GAS served | 15 | 15 | 1 |
| Dinners PEOPLE | 8 | 8 | 0 |
| Dinners ROBOTS | 8 | 8 | 0 |
| No station | - | 0 | 27 |

**stations-broken.json: why do the numbers not match?**
- 3 of the 5 stations are skipped: `east` has the unknown queue `teleport`, `west` has the unknown fuel `DIESEL` and `south` is `circular` without a capacity.
- Only `north` (electric, people, capacity 2) and `tiny` (gas, no restaurant, capacity 1) are left.
- So dining gas cars and dining robot cars have nowhere to go.
- The queues are also too small. The cars are served only every 5 dispatched cars, but both stations together can only hold 3, so they get full and never get to 5. They are served only in `finish()` at the end.
- In the end only 3 cars are served (cars 3, 4 and 10) and the other 27 valid cars are logged as `no station can take car`. The 5 broken cars are rejected same as in the good config.

# 5. Reflection
**What was the hardest part?**
- I think the dispatcher together with the queues, because you have to keep track of which station can take the car, if its full and when to serve all of them. Also the circular queue indexes with `head` and `count` were a bit weird at first.

**What would you do differently?**
- To be honest I'm not sure this lab had a tight deadline and I didnt get to enjoy it.
