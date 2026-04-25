package tn.iit.gateway.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;
import static org.springframework.web.reactive.function.server.RequestPredicates.GET;

@Configuration
public class IndexController {

    @Bean
    public RouterFunction<ServerResponse> indexRouter() {
        return route(GET("/"), request ->
                ServerResponse.ok()
                        .contentType(MediaType.TEXT_HTML)
                        .bodyValue(getIndexHtml())
        );
    }

    private String getIndexHtml() {
        return """
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MediSys Pro - Healthcare Management Platform</title>
    <link href="https://fonts.googleapis.com/css2?family=Space+Grotesk:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --primary: #6366f1;
            --secondary: #8b5cf6;
            --accent: #ec4899;
            --dark: #0f172a;
            --light: #f8fafc;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Space Grotesk', sans-serif;
            background: var(--dark);
            color: white;
            overflow-x: hidden;
            position: relative;
        }

        .grid-bg {
            position: fixed;
            width: 100%;
            height: 100%;
            background-image: 
                linear-gradient(rgba(99, 102, 241, 0.03) 1px, transparent 1px),
                linear-gradient(90deg, rgba(99, 102, 241, 0.03) 1px, transparent 1px);
            background-size: 50px 50px;
            animation: gridMove 20s linear infinite;
            z-index: 0;
        }

        @keyframes gridMove {
            0% { transform: translate(0, 0); }
            100% { transform: translate(50px, 50px); }
        }

        .orb {
            position: fixed;
            border-radius: 50%;
            filter: blur(120px);
            opacity: 0.3;
            pointer-events: none;
            animation: float 25s infinite ease-in-out;
        }

        .orb1 {
            width: 600px;
            height: 600px;
            background: linear-gradient(135deg, var(--primary), var(--secondary));
            top: -200px;
            left: -200px;
        }

        .orb2 {
            width: 500px;
            height: 500px;
            background: linear-gradient(135deg, var(--secondary), var(--accent));
            bottom: -150px;
            right: -150px;
            animation-delay: 5s;
        }

        .orb3 {
            width: 400px;
            height: 400px;
            background: linear-gradient(135deg, var(--accent), var(--primary));
            top: 50%;
            right: 10%;
            animation-delay: 10s;
        }

        @keyframes float {
            0%, 100% { transform: translate(0, 0) rotate(0deg); }
            33% { transform: translate(100px, -100px) rotate(120deg); }
            66% { transform: translate(-80px, 80px) rotate(240deg); }
        }

        .container {
            position: relative;
            z-index: 1;
            max-width: 1400px;
            margin: 0 auto;
            padding: 60px 40px;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            justify-content: center;
        }

        .header {
            text-align: center;
            margin-bottom: 60px;
            animation: fadeInDown 1s ease-out;
        }

        .logo {
            display: inline-flex;
            align-items: center;
            gap: 15px;
            margin-bottom: 30px;
            padding: 15px 30px;
            background: rgba(255, 255, 255, 0.05);
            backdrop-filter: blur(10px);
            border-radius: 50px;
            border: 1px solid rgba(255, 255, 255, 0.1);
        }

        .logo-icon {
            width: 45px;
            height: 45px;
            background: linear-gradient(135deg, var(--primary), var(--secondary));
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.5rem;
        }

        .logo-text {
            font-size: 1.8rem;
            font-weight: 700;
            background: linear-gradient(135deg, white, rgba(255,255,255,0.7));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }

        h1 {
            font-size: 4rem;
            font-weight: 700;
            line-height: 1.1;
            margin-bottom: 25px;
            background: linear-gradient(135deg, white 0%, rgba(255,255,255,0.8) 100%);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
            letter-spacing: -2px;
        }

        .subtitle {
            font-size: 1.3rem;
            color: rgba(255, 255, 255, 0.6);
            font-weight: 400;
            max-width: 600px;
            margin: 0 auto;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 30px;
            margin-bottom: 50px;
        }

        .card {
            position: relative;
            background: rgba(255, 255, 255, 0.03);
            backdrop-filter: blur(20px);
            border-radius: 25px;
            padding: 40px;
            border: 1px solid rgba(255, 255, 255, 0.1);
            text-decoration: none;
            color: white;
            display: block;
            transition: all 0.5s cubic-bezier(0.4, 0, 0.2, 1);
            overflow: hidden;
            animation: fadeInUp 1s ease-out;
        }

        .card:nth-child(2) { animation-delay: 0.15s; }
        .card:nth-child(3) { animation-delay: 0.3s; }
        .card:nth-child(4) { animation-delay: 0.45s; }

        .card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: linear-gradient(135deg, rgba(99, 102, 241, 0.1), rgba(139, 92, 246, 0.1));
            opacity: 0;
            transition: opacity 0.5s;
        }

        .card:hover::before {
            opacity: 1;
        }

        .card:hover {
            transform: translateY(-10px);
            border-color: rgba(99, 102, 241, 0.5);
            box-shadow: 
                0 30px 60px rgba(99, 102, 241, 0.2),
                0 0 0 1px rgba(99, 102, 241, 0.1) inset;
        }

        .card-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 25px;
        }

        .card-icon {
            width: 70px;
            height: 70px;
            background: linear-gradient(135deg, var(--primary), var(--secondary));
            border-radius: 18px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 2.2rem;
            box-shadow: 0 15px 35px rgba(99, 102, 241, 0.3);
            transition: all 0.4s;
        }

        .card:hover .card-icon {
            transform: scale(1.1) rotate(-5deg);
            box-shadow: 0 20px 45px rgba(99, 102, 241, 0.4);
        }

        .card-badge {
            padding: 6px 14px;
            background: rgba(99, 102, 241, 0.2);
            border: 1px solid rgba(99, 102, 241, 0.3);
            border-radius: 18px;
            font-size: 0.8rem;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .card-title {
            font-size: 2rem;
            font-weight: 700;
            margin-bottom: 12px;
            letter-spacing: -1px;
        }

        .card-description {
            font-size: 1rem;
            color: rgba(255, 255, 255, 0.6);
            line-height: 1.6;
            margin-bottom: 25px;
        }

        .card-features {
            display: flex;
            flex-direction: column;
            gap: 10px;
            margin-bottom: 25px;
        }

        .feature {
            display: flex;
            align-items: center;
            gap: 10px;
            font-size: 0.95rem;
            color: rgba(255, 255, 255, 0.7);
        }

        .feature-icon {
            width: 22px;
            height: 22px;
            background: rgba(99, 102, 241, 0.2);
            border-radius: 6px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 0.75rem;
        }

        .card-footer {
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding-top: 20px;
            border-top: 1px solid rgba(255, 255, 255, 0.1);
        }

        .card-action {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            padding: 10px 20px;
            background: rgba(99, 102, 241, 0.2);
            border: 1px solid rgba(99, 102, 241, 0.3);
            border-radius: 10px;
            font-weight: 600;
            font-size: 0.95rem;
            transition: all 0.3s;
        }

        .card:hover .card-action {
            background: rgba(99, 102, 241, 0.3);
            border-color: rgba(99, 102, 241, 0.5);
            transform: translateX(5px);
        }

        .arrow {
            font-size: 1.1rem;
            transition: transform 0.3s;
        }

        .card:hover .arrow {
            transform: translateX(5px);
        }

        .stats {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 25px;
            animation: fadeIn 1.2s ease-out 0.6s both;
        }

        .stat {
            background: rgba(255, 255, 255, 0.03);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.1);
            border-radius: 18px;
            padding: 25px;
            text-align: center;
            transition: all 0.3s;
        }

        .stat:hover {
            background: rgba(255, 255, 255, 0.05);
            border-color: rgba(99, 102, 241, 0.3);
            transform: translateY(-5px);
        }

        .stat-value {
            font-size: 2.2rem;
            font-weight: 700;
            margin-bottom: 8px;
            background: linear-gradient(135deg, var(--primary), var(--secondary));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }

        .stat-label {
            font-size: 0.9rem;
            color: rgba(255, 255, 255, 0.5);
            font-weight: 500;
        }

        @keyframes fadeInDown {
            from {
                opacity: 0;
                transform: translateY(-40px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        @keyframes fadeInUp {
            from {
                opacity: 0;
                transform: translateY(40px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
            }
            to {
                opacity: 1;
            }
        }

        @media (max-width: 1024px) {
            h1 {
                font-size: 3rem;
            }
            .cards {
                grid-template-columns: 1fr;
            }
            .stats {
                grid-template-columns: repeat(2, 1fr);
            }
        }

        @media (max-width: 768px) {
            .container {
                padding: 40px 20px;
            }
            h1 {
                font-size: 2.5rem;
                letter-spacing: -1px;
            }
            .subtitle {
                font-size: 1.1rem;
            }
            .card {
                padding: 30px 20px;
            }
            .card-title {
                font-size: 1.6rem;
            }
            .stats {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <div class="grid-bg"></div>
    <div class="orb orb1"></div>
    <div class="orb orb2"></div>
    <div class="orb orb3"></div>

    <div class="container">
        <div class="header">
            <div class="logo">
                <div class="logo-icon">🏥</div>
                <span class="logo-text">MediSys </span>
            </div>
            <h1>Healthcare Management<br>Platform</h1>
            <p class="subtitle"> Gestion Médicale</p>
        </div>

        <div class="cards">
            <!-- Patient Management -->
            <a href="/patients-view" class="card">
                <div class="card-header">
                    <div class="card-icon">👥</div>
                    <div class="card-badge">Module</div>
                </div>
                <h2 class="card-title">Patient Management</h2>
                <p class="card-description">
                    Gestion complète des dossiers patients avec historique médical et suivi personnalisé.
                </p>
                <div class="card-features">
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Dossiers médicaux électroniques</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Historique des consultations</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Informations personnelles</span>
                    </div>
                </div>
                <div class="card-footer">
                    <div class="card-action">
                        <span>Accéder au module</span>
                        <span class="arrow">→</span>
                    </div>
                </div>
            </a>

            <!-- Doctor Management -->
            <a href="/doctors/view" class="card">
                <div class="card-header">
                    <div class="card-icon">👨‍⚕️</div>
                    <div class="card-badge">Module</div>
                </div>
                <h2 class="card-title">Doctor Management</h2>
                <p class="card-description">
                    Gestion du personnel médical, spécialités et coordination des équipes soignantes.
                </p>
                <div class="card-features">
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Profils médecins détaillés</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Gestion des spécialités</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Planning et disponibilités</span>
                    </div>
                </div>
                <div class="card-footer">
                    <div class="card-action">
                        <span>Accéder au module</span>
                        <span class="arrow">→</span>
                    </div>
                </div>
            </a>

            <!-- Appointments Management -->
            <a href="/appointments/view" class="card">
                <div class="card-header">
                    <div class="card-icon">📅</div>
                    <div class="card-badge">Module</div>
                </div>
                <h2 class="card-title">Appointments</h2>
                <p class="card-description">
                    Planification et gestion des rendez-vous entre patients et médecins.
                </p>
                <div class="card-features">
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Création de rendez-vous</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Confirmation automatique</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Suivi des statuts</span>
                    </div>
                </div>
                <div class="card-footer">
                    <div class="card-action">
                        <span>Accéder au module</span>
                        <span class="arrow">→</span>
                    </div>
                </div>
            </a>

            <!-- Consultations Management -->
            <a href="/consultations/view" class="card">
                <div class="card-header">
                    <div class="card-icon">📋</div>
                    <div class="card-badge">Module</div>
                </div>
                <h2 class="card-title">Consultations</h2>
                <p class="card-description">
                    Enregistrement des consultations médicales et prescriptions détaillées.
                </p>
                <div class="card-features">
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Notes de consultation</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Prescriptions médicales</span>
                    </div>
                    <div class="feature">
                        <div class="feature-icon">✓</div>
                        <span>Historique complet</span>
                    </div>
                </div>
                <div class="card-footer">
                    <div class="card-action">
                        <span>Accéder au module</span>
                        <span class="arrow">→</span>
                    </div>
                </div>
            </a>
        </div>

        <div class="stats">
            <div class="stat">
                <div class="stat-value">24/7</div>
                <div class="stat-label">Disponibilité</div>
            </div>
            <div class="stat">
                <div class="stat-value">100%</div>
                <div class="stat-label">Sécurisé</div>
            </div>
            <div class="stat">
                <div class="stat-value">Cloud</div>
                <div class="stat-label">Infrastructure</div>
            </div>
            <div class="stat">
                <div class="stat-value">Pro</div>
                <div class="stat-label">Version</div>
            </div>
        </div>
    </div>
</body>
</html>
                """;
    }
}