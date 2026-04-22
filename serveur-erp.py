import http.server
import socketserver
import webbrowser
import os

PORT = 3000

class ERPHandler(http.server.SimpleHTTPRequestHandler):
    def do_GET(self):
        if self.path == '/':
            self.path = '/erp-demo.html'
        return http.server.SimpleHTTPRequestHandler.do_GET(self)

os.chdir(os.path.dirname(os.path.abspath(__file__)))

with socketserver.TCPServer(("", PORT), ERPHandler) as httpd:
    print("========================================")
    print("    SERVEUR ERP DEMARRE")
    print("========================================")
    print(f"🌐 Site accessible sur: http://localhost:{PORT}")
    print("📋 Comptes de test :")
    print("   - Admin: admin / admin123")
    print("   - Manager: manager / manager123")
    print("   - User: user / user123")
    print()
    print("Appuyez sur Ctrl+C pour arrêter le serveur")
    print("========================================")
    
    # Ouvrir automatiquement le navigateur
    webbrowser.open(f'http://localhost:{PORT}')
    
    try:
        httpd.serve_forever()
    except KeyboardInterrupt:
        print("\n🛑 Serveur arrêté")
        httpd.shutdown()
