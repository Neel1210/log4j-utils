# log4j2-utils 🚀

[![Maven Central](https://img.shields.io/maven-central/v/in.org.nnm/log4j2-utils.svg?label=Maven%20Central)](https://central.sonatype.com/artifact/in.org.nnm/log4j2-utils)
![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)

**log4j2-utils** is a collection of high-performance, community-driven plugins for _Apache Log4j2_. This project
provides _"plug-and-play"_ extensions designed to solve common logging challenges—such as sensitive data masking and
message transformation—without requiring custom Java code in every microservice.

---

## ✨ Features

* **Easy Configuration**: Simplified programmatic setup for Log4j2.
* **Modern Java Support**: Fully compatible with Java 8 through Java 21+.
* **Checkstyle Verified**: Follows Google Java Style for clean, maintainable code.
* **Log4j2 Integration**: Native support for Log4j2 Core version `2.24.3`.

---

## 🚀 Featured Plugin: MessageRewritePolicy

The `MessageRewritePolicy` allows you to scrub or transform log messages globally using configurable regex patterns
directly in your `log4j2.xml`.

### Key Benefits:

* **Loosely Coupled:** Decouples your masking logic from your application code.
* **Easy Configuration:** Update security policies (like masking new token formats) via XML without redeploying code.

---

## 📦 Installation

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>in.org.nnm</groupId>
    <artifactId>log4j2-utils</artifactId>
    <version>1.0.0</version>
</dependency>
```

For `Gradle` users:

```declarative
implementation("in.org.nnm:log4j2-utils:1.0.0")
```

---

## 🛠 Usage

To use these utilities in your project, ensure you have the necessary Log4j2 dependencies configured.

#### Configuration example `log4j2.xml`

```xml
<Rewrite name="MASKING_REWRITE">
    <MessageRewritePolicy>
        <replace regex="([A-Za-z0-9._%+-])([A-Za-z0-9._%+-]*)(@[A-Za-z0-9.-]+\.[A-Za-z]{2,})"
                 replacement="[EMAIL]"/>
        <replace regex="\+?1?\s*\(?\d{3}\)?[\s.-]?\d{3}[\s.-]?\d{4}"
                 replacement="[PHONE]"/>
        <replace> <!-- Uses a CDATA Section -->
            <regex><![CDATA[[A-Za-z0-9_%+-]{20,}\.[A-Za-z0-9_%+-]{20,}\.[A-Za-z0-9_%+-]+\b]]></regex>
            <replacement>[TOKEN]</replacement>
        </replace>
    </MessageRewritePolicy>
    <Appender-Ref ref="Console"/>
</Rewrite>
```

#### Configuration example `log4j2.yml`

```yaml
rewrite:
  - name: MASKING_REWRITE
    MessageRewritePolicy:
      replace:
        - regex: "([A-Za-z0-9._%+-])([A-Za-z0-9._%+-]*)(@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})"
          replacement: "[EMAIL MASKED]"
        - regex: "\\+?1?\\s*\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4}"
          replacement: "[PHONE]"
        - regex: "[A-Za-z0-9_%+-]{20,}\\.[A-Za-z0-9_%+-]{20,}\\.[A-Za-z0-9_%+-]+\\b"
          replacement: "[TOKEN]"
    AppenderRef:
      - ref: Console
```

#### 👉 log4j2 configuration files :  [Log4j2 Configuration Examples](https://github.com/Neel1210/logging-activity/tree/main/src/main/resources/log4j2-configurations)

---

## 🚀 Demo Project

To see `log4j-utils` in action within a `Spring Boot/Java environment`, check out the demo implementation:

- Repository: [logging-activity](https://github.com/Neel1210/logging-activity)

---

## 🤝 Contributing

Contributions are welcome! If you have a Log4j2 plugin that solves a common problem, feel free to:

* open an issue
* Fork the repository.
* Create a feature branch.
* Submit a Pull Request.

---

## 📬 Contact & Support

Developed by Neelesh Mehar

- Website: nnm.org.in
- GitHub: [@Neel1210](https://github.com/neel1210)

Special thanks to the **Apache Log4j2 Maintainers** for their guidance on this project.