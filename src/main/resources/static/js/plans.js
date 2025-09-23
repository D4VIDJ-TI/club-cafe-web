
// plans.js - Funcionalidades dos planos de assinatura
document.addEventListener('DOMContentLoaded', function() {
    console.log('Plans.js carregado!');
    
    // Toggle entre mensal/anual (se existir)
    const planoToggle = document.getElementById('planoToggle');
    if (planoToggle) {
        planoToggle.addEventListener('change', function() {
            const preços = document.querySelectorAll('.price');
            const periodos = document.querySelectorAll('.price-period');
            
            if (this.checked) {
                // Mensal
                periodos.forEach(p => p.textContent = 'por mês');
                // Aqui você pode alterar os preços se quiser
            } else {
                // Anual
                periodos.forEach(p => p.textContent = 'por ano');
                // Aqui você pode alterar os preços se quiser
            }
        });
    }
    
    // Destaque ao passar o mouse nos planos
    const planos = document.querySelectorAll('.pricing-card');
    planos.forEach(plano => {
        plano.addEventListener('mouseenter', function() {
            this.style.transform = 'translateY(-5px) scale(1.02)';
        });
        
        plano.addEventListener('mouseleave', function() {
            this.style.transform = 'translateY(0) scale(1)';
        });
    });
    
    // Animação de contagem (para números)
    function animarContagem(elemento, valorFinal, duracao = 2000) {
        let valorInicial = 0;
        const incremento = valorFinal / (duracao / 16);
        
        const timer = setInterval(() => {
            valorInicial += incremento;
            if (valorInicial >= valorFinal) {
                elemento.textContent = valorFinal;
                clearInterval(timer);
            } else {
                elemento.textContent = Math.floor(valorInicial);
            }
        }, 16);
    }
    
    // Animar estatísticas quando visíveis
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                const contadores = entry.target.querySelectorAll('[data-count]');
                contadores.forEach(contador => {
                    const valorFinal = parseInt(contador.getAttribute('data-count'));
                    animarContagem(contador, valorFinal);
                });
            }
        });
    });
    
    const secoesComContagem = document.querySelectorAll('.stats-section');
    secoesComContagem.forEach(secao => {
        observer.observe(secao);
    });
});