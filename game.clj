(def lower-bound (atom nil))
(def upper-bound (atom nil))
(def current-guess (atom nil))

(defn start [n m]
  (reset! lower-bound n)
  (reset! upper-bound m)
  (reset! current-guess (quot (+ n m) 2))
  "i am ready")

(defn guess-my-number []
  @current-guess)

(defn smaller []
  (reset! upper-bound (dec @current-guess))
  (reset! current-guess (quot (+ @lower-bound @upper-bound) 2))
  @current-guess)

(defn bigger []
  (reset! lower-bound (inc @current-guess))
  (reset! current-guess (quot (+ @lower-bound @upper-bound) 2))
  @current-guess)