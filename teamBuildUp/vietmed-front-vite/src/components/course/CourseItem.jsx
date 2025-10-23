
function HeartIconBtn({ isFavorite = false }) {

    return (
        <button className="btn">
            <img className="btn__img" src={isFavorite ? "/img/heart-fill-icon.svg" :  "/img/heart-icon.svg"}/>
        </button>
    )
}

function LinkIconBtn({ link }) {

    return (
        <a className="btn" href={link} target="_blank" rel="noreferrer">
            <img className="btn__img" src="/img/link-icon.svg" alt="" />
        </a>
    )
}

export default function CourseItem( {title, description, thumbnail, isFavorite, link}) {

    // const course = {
    //     title : '!입문자를 위한, HTML&CSS 웹 개발 입moon',
    //     description : '!웹 개발에 필요한 기본 지식을 배웁니다! ',
    //     image : './img/htmlcss.png',
    //     alt : '!강의 이미지'
    // };
    // const isEmpty = false;

    // if (isEmpty) {
    //     return (
    //         <p>강의가 없습니다.</p>
    //     )
    // }

    return (
        <article className="course">
            <img className="course__img" src={thumbnail} alt="강의 이미지" />
            <div className="course__body">
                <div className="course__title">{title}</div>
                <div className="course__description">{description}</div>
            </div>
            <div className="course__icons">
                {/* <button className="btn"> */}
                <HeartIconBtn isFavorite={isFavorite} />
                {/* </button> */}
                {link && <LinkIconBtn link={link}/>}
            </div>
        </article>
    );
}