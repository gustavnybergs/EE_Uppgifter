# GDPR och Loggning - Anteckningar

## 1. Personuppgifter som kan förekomma i loggar
- Produktnamn (om de innehåller personlig info)
- IP-adresser från requests
- Användarnamn (om vi lägger till autentisering)
- Email-adresser
- Söktermer som kan innehålla personlig data

## 2. Maskering av känslig data
- **ALDRIG** logga lösenord eller säkerhetstoken
- Maskera email: `user@example.com` → `u***@example.com`
- Maskera IP: `192.168.1.100` → `192.168.***.***`
- Använd logger nivåer: DEBUG endast i dev-miljö

### Exempel på säker loggning:
```java
// DÅLIGT ❌
logger.info("User {} logged in with password {}", email, password);

// BRA ✅
logger.info("User {} logged in successfully", maskEmail(email));
```

## 3. Retention Policy (Lagringstid)
- **Produktions-loggar**: Max 90 dagar
- **Error-loggar**: Max 1 år
- **Debug-loggar**: Endast i dev, raderas dagligen
- Automatisk radering med log rotation

### Konfiguration i application.properties:
```properties
# Log rotation
logging.file.max-size=10MB
logging.file.max-history=30
```

## 4. GDPR Compliance Checklist
- [ ] Logga INTE onödiga personuppgifter
- [ ] Maskera känslig data
- [ ] Implementera log rotation
- [ ] Radera gamla loggar automatiskt
- [ ] Dokumentera vad som loggas
- [ ] Möjlighet att radera användardata (rätten att bli glömd)
- [ ] Använd strukturerad loggning (för enklare sökning/radering)

## 5. Best Practices
1. **Minimal data**: Logga bara vad som behövs
2. **Separera loggar**: Olika filer för olika typer
3. **Kryptera loggar**: I känsliga system
4. **Access control**: Begränsa vem som kan läsa loggar
5. **Audit trail**: Logga när någon läser känsliga loggar