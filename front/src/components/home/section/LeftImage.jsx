import React from 'react';
import { Carousel } from 'react-bootstrap';
import nature1 from '../../../assets/nature1.jpg';
import nature2 from '../../../assets/nature2.jpg';
import nature3 from '../../../assets/nature3.jpg';
import nature4 from '../../../assets/nature4.jpg';

const LeftImage = () => {
    return (
        <div className="col-md-6 d-flex justify-content-center mb-4 mb-md-0">
            <Carousel>
                <Carousel.Item>
                    <img
                        className="d-block w-100"
                        src={nature1}
                        alt="Nature écologique"
                        style={{ height: '1000px', objectFit: 'cover' }}
                    />
                </Carousel.Item>
                <Carousel.Item>
                    <img
                        className="d-block w-100"
                        src={nature2}
                        alt="Nature et durabilité"
                        style={{ height: '1000px', objectFit: 'cover' }}
                    />
                </Carousel.Item>
                <Carousel.Item>
                    <img
                        className="d-block w-100"
                        src={nature3}
                        alt="Écologie en action"
                        style={{ height: '1000px', objectFit: 'cover' }}
                    />
                </Carousel.Item>
                <Carousel.Item>
                    <img
                        className="d-block w-100"
                        src={nature4}
                        alt="Écologie"
                        style={{ height: '1000px', objectFit: 'cover' }}
                    />
                </Carousel.Item>
            </Carousel>
        </div>
    );
};

export default LeftImage;