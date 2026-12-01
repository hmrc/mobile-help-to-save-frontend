/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.mobilehelptosavefrontend.controllers


import org.mockito.Mockito.*
import org.scalatest.matchers.should.Matchers.shouldBe
import org.scalatestplus.mockito.MockitoSugar
import org.scalatestplus.play.PlaySpec
import play.api.{Configuration, Environment}
import uk.gov.hmrc.mobilehelptosavefrontend.config.AppConfig

class AppConfigSpec extends PlaySpec with MockitoSugar{

  "AppConfig" should {

    "return the correct report a problem partial URL" in {
      val configuration = mock[Configuration]
      val env = mock[Environment]
       when(configuration.getOptional[String]("contact-frontend.host"))
         .thenReturn(Some("http://localhost:9250"))

      val appConfig = new AppConfig(configuration, env)

      appConfig.reportAProblemPartialUrl shouldBe
        "http://localhost:9250/contact/problem_reports_ajax?service=MyService"
    }

    "return the correct report a problem non-JS URL" in {
      val configuration = mock[Configuration]
      val env = mock[Environment]
      when(configuration.getOptional[String]("contact-frontend.host"))
        .thenReturn(Some("http://localhost:9250"))

      val appConfig = new AppConfig(configuration, env)

      appConfig.reportAProblemNonJSUrl shouldBe
        "http://localhost:9250/contact/problem_reports_nonjs?service=MyService"
    }

    "use an empty host when contact-frontend.host is not configured" in {
      val configuration = Configuration.empty
      val env = Environment.simple()

      val appConfig = new AppConfig(configuration, env)

      appConfig.reportAProblemPartialUrl shouldBe
        "/contact/problem_reports_ajax?service=MyService"

      appConfig.reportAProblemNonJSUrl shouldBe
        "/contact/problem_reports_nonjs?service=MyService"
    }
  }

}
