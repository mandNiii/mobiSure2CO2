import React from 'react';
import labelsHome from '../../../labels/LabelsHome';

const articles = Object.values(labelsHome.latestArticles).filter(article => article.imgSrc && article.imgAlt && article.title && article.text && article.link);

const Actualite = () => {
    return (
        <div className="py-5 bg-light">
            <h2 className="text-center text-primary mb-4">Derniers articles</h2>
            <div className="row">
                {articles.map((article, index) => (
                    <div className="col-md-4" key={index}>
                        <div className="card border-0 shadow-sm">
                            <img 
                                src={article.imgSrc} 
                                className="card-img-top" 
                                alt={article.imgAlt} 
                                style={{ width: "416px", height: "200px", objectFit: "cover" }}
                            />
                            <div className="card-body">
                                <h5 className="card-title">{article.title}</h5>
                                <p className="card-text text-muted">{article.text}</p>
                                <a href={article.link} 
                                     className="btn btn-primary btn-sm" target="_blank" rel="noopener noreferrer">
                                    Lire plus
                                </a>
                            </div>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default Actualite;