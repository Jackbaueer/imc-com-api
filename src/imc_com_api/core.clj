(ns imc-com-api.core

(:require [io.pedestal.http.route :as route]
  [io.pedestal.http :as http]))

(defn- valor-imc [peso altura] (/ peso (* altura altura))

  (defn indicador-imc [peso altura]
    (let [resultado-calculo-imc (valor-imc peso altura)]
      (if (< resultado-calculo-imc 18.5)
        :baixo-peso

        (if (< resultado-calculo-imc 24.9)
          :peso-ideal
          :acima-peso)))))


(defn kurama
  [request]
  (print request)
  {:status 200  :body (str  (get-in request[:query-params :name] " SEU IMC ESTÁ  : " (indicador-imc 99 1.80)))})

(def routes (route/expand-routes #{["/hello" :get kurama :route-name :hello-word]}))


(def service-map {::http/routes routes
                  ::http/port 7777
                  ::http/type :jetty
                  ::http/join? false})

(http/start (http/create-server service-map))



(println " SEU IMC ESTÁ SENDO ANALISADO" indicador-imc 80 1.8 )


